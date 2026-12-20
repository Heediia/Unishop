package tn.unishop.soa;

import org.camunda.bpm.engine.delegate.BpmnError;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

// Tache "Creer la commande" : consomme les services REST de l'evaluation 2
//   GET  /api/clients      (recherche du client par e-mail)
//   POST /api/clients      (creation si le client n'existe pas)
//   POST /api/commandes    (creation de la commande)
@Component("creerCommande")
public class CreerCommande implements JavaDelegate {

    private final RestClient api = RestClient.create("http://localhost:8081");

    @Override
    public void execute(DelegateExecution execution) {
        String nom = String.valueOf(execution.getVariable("nom"));
        String email = String.valueOf(execution.getVariable("email"));
        long produitId = ((Number) execution.getVariable("produitId")).longValue();
        int quantite = ((Number) execution.getVariable("quantite")).intValue();

        try {
            long clientId = trouverOuCreerClient(nom, email);

            Map<String, Object> demande = Map.of(
                    "clientId", clientId,
                    "lignes", List.of(Map.of("produitId", produitId, "quantite", quantite)));

            Map<?, ?> reponse = api.post().uri("/api/commandes")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(demande).retrieve().body(Map.class);

            execution.setVariable("commandeId", String.valueOf(reponse.get("id")));
            execution.setVariable("montantTotal", String.valueOf(reponse.get("total")));
            execution.setVariable("message", "Commande confirmee");
        } catch (HttpClientErrorException e) {
            // Refus de l'API (400, 404, 409, 422) : le processus suit le chemin d'erreur
            execution.setVariable("message", "Refus de l'API : " + e.getStatusCode());
            throw new BpmnError("COMMANDE_REFUSEE");
        }
    }

    // Cherche le client par e-mail, sinon le cree
    private long trouverOuCreerClient(String nom, String email) {
        List<?> clients = api.get().uri("/api/clients").retrieve().body(List.class);
        if (clients != null) {
            for (Object o : clients) {
                Map<?, ?> c = (Map<?, ?>) o;
                if (email.equalsIgnoreCase(String.valueOf(c.get("email")))) {
                    return ((Number) c.get("id")).longValue();
                }
            }
        }
        Map<String, Object> nouveau = Map.of("nom", nom, "prenom", "Client", "email", email);
        Map<?, ?> cree = api.post().uri("/api/clients")
                .contentType(MediaType.APPLICATION_JSON)
                .body(nouveau).retrieve().body(Map.class);
        return ((Number) cree.get("id")).longValue();
    }
}
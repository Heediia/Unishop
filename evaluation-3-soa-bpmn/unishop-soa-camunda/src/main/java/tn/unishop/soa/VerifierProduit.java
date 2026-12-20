package tn.unishop.soa;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import java.util.Map;

// Tache "Verifier le produit" : consomme le service REST GET /api/produits/{id}
@Component("verifierProduit")
public class VerifierProduit implements JavaDelegate {

    // Adresse de l'API de l'evaluation 2
    private final RestClient api = RestClient.create("http://localhost:8081");

    @Override
    public void execute(DelegateExecution execution) {
        // Valeurs saisies dans le formulaire de depart
        long id = ((Number) execution.getVariable("produitId")).longValue();
        long quantite = ((Number) execution.getVariable("quantite")).longValue();
        try {
            Map<?, ?> produit = api.get().uri("/api/produits/{id}", id).retrieve().body(Map.class);
            int stock = ((Number) produit.get("stock")).intValue();
            boolean ok = stock >= quantite;
            // La passerelle BPMN lit cette variable pour choisir le chemin
            execution.setVariable("stockOk", ok);
            execution.setVariable("message", ok ? "Stock disponible" : "Stock insuffisant : " + stock);
        } catch (HttpClientErrorException.NotFound e) {
            execution.setVariable("stockOk", false);
            execution.setVariable("message", "Produit introuvable");
        }
    }
}

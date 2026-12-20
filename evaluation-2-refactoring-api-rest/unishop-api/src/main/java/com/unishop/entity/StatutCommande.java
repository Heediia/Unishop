package com.unishop.entity;

public enum StatutCommande {
    EN_ATTENTE, VALIDEE, EXPEDIEE, LIVREE, ANNULEE;

    /** Cycle de vie : EN_ATTENTE -> VALIDEE -> EXPEDIEE -> LIVREE ; annulation depuis EN_ATTENTE ou VALIDEE. */
    public boolean peutPasserA(StatutCommande cible) {
        return switch (this) {
            case EN_ATTENTE -> cible == VALIDEE || cible == ANNULEE;
            case VALIDEE    -> cible == EXPEDIEE || cible == ANNULEE;
            case EXPEDIEE   -> cible == LIVREE;
            case LIVREE, ANNULEE -> false;
        };
    }
}

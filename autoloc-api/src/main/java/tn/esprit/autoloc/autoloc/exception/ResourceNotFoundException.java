package tn.esprit.autoloc.autoloc.exception;

public class ResourceNotFoundException extends RuntimeException {

    // Recherche par identifiant
    public ResourceNotFoundException(String ressource, String id) {
        this(ressource, "l'identifiant", id);
    }

    // Recherche par n'importe quel attribut (nom, immatriculation, ...)
    public ResourceNotFoundException(String ressource, String attribut, Object valeur) {
        super(ressource + " introuvable avec " + attribut + " = " + valeur);
    }
}

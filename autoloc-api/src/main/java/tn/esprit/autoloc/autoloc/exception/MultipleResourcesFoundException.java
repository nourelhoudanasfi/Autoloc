package tn.esprit.autoloc.autoloc.exception;

// Levée quand une recherche censée retourner un seul résultat en trouve plusieurs
public class MultipleResourcesFoundException extends RuntimeException {

    public MultipleResourcesFoundException(String ressource, String attribut, Object valeur, int nombre) {
        super(nombre + " " + ressource + "(s) trouvé(e)s avec " + attribut + " = " + valeur
                + " : le résultat n'est pas unique.");
    }
}

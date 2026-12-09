package tn.esprit.autoloc.autoloc;

import tn.esprit.autoloc.autoloc.exception.MultipleResourcesFoundException;
import tn.esprit.autoloc.autoloc.exception.ResourceNotFoundException;

import java.util.List;

public class Utils {

    private Utils() {
    }

    public static boolean isNotEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    // Retourne l'unique élément de la liste :
    // aucun élément -> ResourceNotFoundException (404),
    // plusieurs éléments -> MultipleResourcesFoundException (409).
    public static <T> T uniqueResult(List<T> resultats, String ressource, String attribut, Object valeur) {
        if (resultats.isEmpty()) {
            throw new ResourceNotFoundException(ressource, attribut, valeur);
        }
        if (resultats.size() > 1) {
            throw new MultipleResourcesFoundException(ressource, attribut, valeur, resultats.size());
        }
        return resultats.get(0);
    }
}

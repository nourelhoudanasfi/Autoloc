package tn.esprit.autoloc.autoloc.calcul;

import org.springframework.stereotype.Component;

@Component("LONGUE_DUREE")
public class LongueDureeStrategy implements OffreStrategy {

    @Override
    public double calculer(double tarifJournalier, int nbJours) {
        double total = tarifJournalier * 0.75 * nbJours;
        if (total > 2000) {
            total = total * 0.95;
        }
        return total;
    }
}
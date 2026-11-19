package tn.esprit.autoloc.autoloc;

public class Utils {

    private Utils() {
    }

    public static boolean isNotEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }
}
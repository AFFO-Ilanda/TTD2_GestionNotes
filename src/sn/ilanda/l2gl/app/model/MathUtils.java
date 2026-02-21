package sn.ilanda.l2gl.app.model;

public final class MathUtils {

    // Empêche l'instanciation
    private MathUtils() {
        throw new IllegalStateException("Classe utilitaire - instanciation interdite");
    }

    // Méthode utilitaire pour arrondir à 2 décimales
    public static double arrondir2(double valeur) {
        return Math.round(valeur * 100.0) / 100.0;
    }

    // Méthode utilitaire pour vérifier un intervalle
    public static boolean estDansIntervalle(double valeur, double min, double max) {
        return valeur >= min && valeur <= max;
    }
}
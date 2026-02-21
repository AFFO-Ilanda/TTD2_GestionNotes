package sn.ilanda.l2gl.app;

import sn.ilanda.l2gl.app.model.Etudiant;
import sn.ilanda.l2gl.app.model.Module;
import sn.ilanda.l2gl.app.model.Note;
import sn.ilanda.l2gl.app.model.MathUtils;

public class Main {

    public static void main(String[] args) {

        try {

            System.out.println("===== TD2 - Gestion des Notes =====\n");

            // ===== Création des étudiants =====
            Etudiant e1 = new Etudiant("2026-001", "Awa");
            Etudiant e2 = new Etudiant("2026-002"); // constructeur surchargé

            System.out.println("Etudiants créés :");
            System.out.println(e1);
            System.out.println(e2);

            System.out.println("\nNombre total étudiants : " + Etudiant.getCompteur());

            // ===== Création des modules =====
            Module m1 = new Module("JAVA", "Programmation Java", 2.0);
            Module m2 = new Module("MATH", "Mathématiques"); // coeff = 1.0

            System.out.println("\nModules :");
            System.out.println(m1);
            System.out.println(m2);

            // ===== Création note valide =====
            double noteValide = 17.5;

            // utilisation MathUtils (intervalle)
            if (!MathUtils.estDansIntervalle(noteValide, 0, 20)) {
                throw new IllegalArgumentException("Note invalide avant création !");
            }

            Note n1 = new Note(e1, m1, noteValide);

            System.out.println("\nNote valide :");
            System.out.println(n1);

            // utilisation MathUtils (arrondi)
            double pointsArrondis = MathUtils.arrondir2(n1.points());
            System.out.println("Points calculés (arrondis) : " + pointsArrondis);

            // ===== Test note invalide =====
            System.out.println("\nTest note invalide (doit lever exception) :");
            Note n2 = new Note(e2, m2, 25); // Exception attendue

        } catch (IllegalArgumentException e) {
            System.out.println("Erreur capturée : " + e.getMessage());
        }

        // ===== BILAN FINAL =====
        System.out.println("\n===== BILAN TD2 =====");
        System.out.println(
                "BILAN TD2: Etudiants créés: "
                        + Etudiant.getCompteur()
                        + " Dernière note: 17.5/20"
                        + " Points (coeff): 35.0"
        );
    }
}
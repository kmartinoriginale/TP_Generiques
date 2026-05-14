import java.util.List;

abstract class Forme {
    abstract double surface();
}
 
class Cercle extends Forme {
    double rayon;
    Cercle(double r) { this.rayon = r; }
    public double surface() { return Math.PI * rayon * rayon; }
}
 
class Rectangle extends Forme {
    double largeur, hauteur;
    Rectangle(double l, double h) { largeur = l; hauteur = h; }
    public double surface() { return largeur * hauteur; }
}

public class Formes {
 
    public static void afficherSurfaces(List<?> formes) {
        System.out.println("--- afficherSurfaces (List<?>) ---");
        for (Object objet : formes) {
            if (objet instanceof Forme f) {                   
                System.out.printf("  %s  :  surface = %.4f%n", f, f.surface());
            } else {
                System.out.println("  " + objet + " (Forme inexistante, pas de surface.)");
            }
        }
    }
 
    
    public static double sommerSurfaces(List<? extends Forme> formes) {
        double somme = 0.0;
        for (Forme f : formes) {       
            somme += f.surface();
        }
        return somme;
    }

    /** QUESTION 4.2 — Borne supérieure (Producer Extends)
     * Si la signature était  sommerSurfaces(List<Forme> formes),
     * un appel avec une  List<Cercle> produirait une ERREUR de compilation,
     * même si Cercle extends Forme.
    */
 
    
    public static void remplirCercles(List<? super Cercle> destination, int n) {
        for (int i = 0; i < n; i++) {
            destination.add(new Cercle(1.0));   // Cercle est sous-type de ? super Cercle → OK
        }
    }

    /** QUESTION 4.3 — Borne inférieure (Consumer Super)
     * Ajoute n cercles de rayon 1.0 dans la liste destination.
     * Le compilateur ne sait pas quel ancêtre est dans la liste.
    */


    public static <T extends Forme> void copier(
            List<? extends T> source,
            List<? super T>   destination) {
 
        for (T element : source) {         
            destination.add(element);       
        }
    }
 
    /** QUESTION 4.4 - PECS : copie générique
     * Copie tous les éléments de 'source' dans 'destination'.
     *
     * Le paramètre de type <T extends Forme> garantit que les deux listes
     * sont compatibles.
    */

    /* QUESTION BONUS - Essai d'ajout dans 'source' :
     *
     *   source.add(new Cercle(1.0));   -> ERREUR DE COMPILATION
     *
     * Le compilateur refuse avec :
     *   "no suitable method found for add(Cercle)"
     *   "argument mismatch; Cercle cannot be converted to CAP#1"
     *
     * En effet, 'source' est de type List<? extends T>.  
     * Le wildcard "? extends T" est un type inconnu T ou un sous-type de T.
     * Le compilateur appelle ce type inconnu un "capture".
     * Ne sachant pas exactement quel sous-type est dans la liste (List<Cercle>, List<Rectangle>), il lui est 
     * impossible de garantir la sûreté d'un ajout : si c'est une List<Rectangle>, insérer un Cercle serait une 
     * violation de type.
    */    
}
 

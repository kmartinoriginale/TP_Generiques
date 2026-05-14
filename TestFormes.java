import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
 
public class TestFormes {
 
    public static void main(String[] args) {
 
        System.out.println("========== Afficher Surfaces ==========");
 
        List<Cercle>    cercles    = Arrays.asList(new Cercle(3.0), new Cercle(5.0));
        List<Rectangle> rectangles = Arrays.asList(new Rectangle(4, 6), new Rectangle(2, 10));
 
        Formes.afficherSurfaces(cercles);     
        Formes.afficherSurfaces(rectangles);  
 
        System.out.println();
 
       
        System.out.println("========== Sommer Surfaces ==========");
 
        double sommeCercles    = Formes.sommerSurfaces(cercles);
        double sommeRectangles = Formes.sommerSurfaces(rectangles);
 
        System.out.printf("Somme surfaces cercles    : %.4f%n", sommeCercles);
        System.out.printf("(attendu : π×9 + π×25 = %.4f)%n", Math.PI * 9 + Math.PI * 25);
 
        System.out.printf("Somme surfaces rectangles : %.4f%n", sommeRectangles);
        System.out.printf("(attendu : 24.0 + 20.0 = 44.0000)%n");
 
        List<Forme> mixte = new ArrayList<>();
        mixte.add(new Cercle(1.0));
        mixte.add(new Rectangle(3, 4));
        System.out.printf("Somme liste mixte : %.4f  (attendu : π + 12 ≈ 15.1416)%n",
                Formes.sommerSurfaces(mixte));
 
        System.out.println();
 
        
        System.out.println("========== Remplir Cercles ==========");
 
        List<Forme>  formesDest  = new ArrayList<>();   
        List<Cercle> cerclesDest = new ArrayList<>();   
 
        Formes.remplirCercles(formesDest,  3);
        Formes.remplirCercles(cerclesDest, 2);
 
        System.out.println("formesDest  après remplirCercles(3) : " + formesDest.size()  + " éléments");
        System.out.println("cerclesDest après remplirCercles(2) : " + cerclesDest.size() + " éléments");
        for (Forme f : formesDest) {
            System.out.printf("%s surface=%.4f%n", f, f.surface());
        }
 
        System.out.println();
 

        System.out.println("========== Copier (PECS) ==========");
 
        List<Cercle> source = Arrays.asList(new Cercle(2.0), new Cercle(4.0));
        List<Forme>  destination = new ArrayList<>();
 
        Formes.copier(source, destination);
 
        System.out.println("Éléments copiés dans destination (" + destination.size() + ") :");
        for (Forme f : destination) {
            System.out.printf("%s surface=%.4f%n", f, f.surface());
        }
 
        List<Rectangle> srcRect = Arrays.asList(new Rectangle(5, 2), new Rectangle(3, 3));
        List<Forme>     destRect = new ArrayList<>();
        Formes.copier(srcRect, destRect);
        System.out.println("Copie rectangles → List<Forme> : " + destRect.size() + " éléments copiés ");
 
        System.out.println();
        System.out.println("========== Résumé PECS ==========");
        System.out.println("Producer Extends : List<? extends T>  →  on LIT  (source)");
        System.out.println("Consumer Super   : List<? super T>    →  on ÉCRIT (destination)");
        System.out.println("Bonus : ajouter dans 'source' (? extends T) → ERREUR COMPILATION");
        System.out.println("Le compilateur protège le type inconnu : impossible de garantir la compatibilité.");
    }
}
 

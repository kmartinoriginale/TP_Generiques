import java.util.Arrays;
import java.util.List;

public class TestStats {
 
    public static void main(String[] args) {
 
        System.out.println("=== Stats<Integer> ===");
        List<Integer> entiers = Arrays.asList(4, 8, 15, 16, 23, 42);
        Stats<Integer> statsInt = new Stats<>(entiers);
        System.out.println("Valeurs   : " + entiers);
        System.out.printf("Moyenne   : %.4f%n", statsInt.moy());
        System.out.println("Mini       : " + statsInt.min());
        System.out.println("Maxi       : " + statsInt.max());
        System.out.printf("Écart-type: %.4f%n", statsInt.ecartType());
        System.out.println(statsInt);
        System.out.println();
 

        System.out.println("=== Stats<Double> ===");
        List<Double> doubles = Arrays.asList(1.5, 2.7, 3.3, 4.0, 5.8);
        Stats<Double> statsDbl = new Stats<>(doubles);
        System.out.println("Valeurs   : " + doubles);
        System.out.printf("Moyenne   : %.4f%n", statsDbl.moy());
        System.out.println("Mini       : " + statsDbl.min());
        System.out.println("Maxi       : " + statsDbl.max());
        System.out.printf("Écart-type: %.4f%n", statsDbl.ecartType());
        System.out.println();
 

        System.out.println("=== Méthode statique somme() ===");
        double sommeInt = Stats.somme(entiers);
        System.out.printf("Somme des entiers  : %.1f  (attendu : 108.0)%n", sommeInt);
        double sommeDouble = Stats.somme(doubles);
        System.out.printf("Somme des doubles  : %.1f  (attendu : 17.3)%n", sommeDouble);
        List<Long> longs = Arrays.asList(100L, 200L, 300L);
        double sommeLong = Stats.somme(longs);
        System.out.printf("Somme    : %.1f  (attendu : 600.0)%n", sommeLong);
        System.out.println();

        
        System.out.println("La ligne  Stats<String>  ne compile pas.");

        /*
            La ligne ci au-dessus ne compile pas.
            Le compilateur Java renvoie une erreur :
                - error: type argument String is not within bounds of type-variable T
                       
           String n'étend pas Number la contrainte <T extends Number>
           est vérifiée de façon statique lors de la compilation et avant 
           l'exécution. Le code est donc rejeté.
        
        */ 
    }
}
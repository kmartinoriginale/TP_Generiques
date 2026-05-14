import java.util.List;

public class Stats<T extends Number> {
    private final List<T> valeurs;

    public Stats(List<T> valeurs) {
       if (valeurs == null || valeurs.isEmpty()) {
            throw new IllegalArgumentException("La liste ne peut pas être nulle ou vide.");
        }
        this.valeurs = valeurs;
    }


    public double moy() {
        double som = 0.0;
        for (T num : valeurs) {
            som += num.doubleValue();
        }
        return som / valeurs.size();
    }


    public T min() {
        T mini = valeurs.get(0);
        for (T num : valeurs) {
            if (num.doubleValue() < mini.doubleValue()) {
                mini = num;
            }
        }
        return mini;
    }

    public T max() {
        T maxi = valeurs.get(0);
        for (T num : valeurs) {
            if (num.doubleValue() > maxi.doubleValue()) {
                maxi = num;
            }
        }
        return maxi;
    }


    public double ecartType() {
        double moy = moy();
        double sommeCarre = 0.0;
        for (T n : valeurs) {
            double diff = n.doubleValue() - moy;
            sommeCarre += diff * diff;
        }
        return Math.sqrt(sommeCarre / valeurs.size());
    }


    public static <T extends Number> double somme(List<T> liste) {
        double total = 0.0;
        for (T num : liste) {
            total += num.doubleValue();
        }
        return total;
    }


    @Override
    public String toString() {
        return "Stats{"
                + "n=" + valeurs.size()
                + ", moyenne=" + moy()
                + ", mini=" + min()
                + ", maxi=" + max()
                + ", ecartType=" + String.format("%.4f", ecartType())
                + '}';
    }
}

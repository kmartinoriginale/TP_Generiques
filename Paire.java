class Paire<A, B> {
    private A premier;
    private B second;

    public Paire() {
        this.premier = null;
        this.second = null;
    }

    public Paire(A premier, B second) {
        this.premier = premier;
        this.second = second;
    }

    public A getPremier() {
        return premier;
    }

    public B getSecond() {
        return second;
    }

    @Override
    public String toString() {
        return "(" + premier + ", " + second + ")";
    }


    public static <A, B> Paire<B, A> inverser(Paire<A, B> p) {
        return new Paire<>(p.getSecond(), p.getPremier());
    }


    public class MainPaire {
        public static void main(String[] args) {
            Paire<String, Integer> p1 = new Paire<>("Alice", 42);
            System.out.println("Paire originale: " + p1);

            Paire<Integer, String> p2 = Paire.inverser(p1);
            System.out.println("Paire inversée: " + p2);

            Paire<Double, Boolean> p3 = new Paire<>(3.14, true);
            System.out.println("Types : " + p3.getPremier().getClass().getSimpleName() + " - " + p3.getSecond().getClass().getSimpleName());
        }
    }
}
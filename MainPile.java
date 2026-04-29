public class MainPile {
    public static void main(String[] args) {

        Pile<Integer> pile = new Pile<>();
        pile.empiler(1);
        pile.empiler(2);
        pile.empiler(3);
        pile.empiler(4);
        pile.empiler(5);

        System.out.println("Pile initiale : " + pile);

        Integer valeurRetiree = pile.depiler();
        System.out.println("Valeur retirée : " + valeurRetiree);

        Pile<Integer> inverse = PileUtils.inverser(pile);
        System.out.println("Pile inversée : " + inverse);

        System.out.println("Pile après inversion : " + pile);
    }
}


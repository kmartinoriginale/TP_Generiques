public class PileUtils {
    /**
* Retourne une nouvelle pile qui est l'inversion de la pile donnée.
* La pile d'origine ne doit PAS être modifiée.
*/

    public static <T> Pile<T> inverser(Pile<T> source) {
        Pile<T> temp = new Pile<>();

        // Nous faisons le vide de la source vers temp pour ne pas modifier la source
        while (!source.estVide()) {
            temp.empiler(source.depiler());
        }

        // Puis la vide de temp dans resultat et restaurons source en même temps
        Pile<T> resultat = new Pile<>();
        while (!temp.estVide()) {
            T element = temp.depiler();
            source.empiler(element);   // source retrouve son ordre original
            resultat.empiler(element); // resultat = ordre original aussi... 
        }

        // resultat doit être l'inverse que l'on retourne via temp
        while (!resultat.estVide()) {
            temp.empiler(resultat.depiler());
        }
        return temp; // temp contient maintenant la pile réellement inversée
    }
}
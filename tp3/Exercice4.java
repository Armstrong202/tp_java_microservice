23public class Exercice4 {
    public static void main(String[] args) {
        String mot = "baobab";
        char lettre = 'b';

        System.out.println("Mot : " + mot);
        System.out.println("Lettre recherchée : " + lettre);

        for (int i = 0; i < mot.length(); i++) {
            if (mot.charAt(i) == lettre) {
                System.out.println("Lettre trouvée à la position : " + i);
            }
        }
    }
}

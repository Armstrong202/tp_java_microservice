import java.util.Scanner;

public class Exercice9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Tirage aléatoire entre 1 et 10
        int nbAleatoire = (int)(Math.random() * 10 + 1);
        int essais = 0;
        int saisie;

        System.out.println("Devinez le nombre (entre 1 et 10) :");

        // Boucle jusqu'à trouver
        do {
            saisie = sc.nextInt();
            essais++;
            if (saisie < nbAleatoire) {
                System.out.println("Trop petit !");
            } else if (saisie > nbAleatoire) {
                System.out.println("Trop grand !");
            }
        } while (saisie != nbAleatoire);

        System.out.println("Bravo ! Vous avez trouvé en " + essais + " essais.");
    }
}

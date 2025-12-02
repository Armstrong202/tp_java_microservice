import java.util.Scanner;

public class TP03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Menu TP03 : Collections et Structures Répétitives ---");
            System.out.println("1. Tirage aléatoire jusqu'à trouver un nombre");
            System.out.println("2. Suite aléatoire pair + deux impairs");
            System.out.println("3. Déclaration de tableaux (version tableau)");
            System.out.println("4. Déclaration de tableaux (version ArrayList)");
            System.out.println("5. ArrayList → HashMap (version ArrayList)");
            System.out.println("6. ArrayList → HashMap (version HashMap)");
            System.out.println("7. Fréquence des mots par longueur");
            System.out.println("8. Jeu du pendu (détection des lettres)");
            System.out.println("9. Quitter");
            System.out.print("Votre choix : ");

            int choix = sc.nextInt();

            if (choix == 1) {
                TirageNombre.main(args);
            } else if (choix == 2) {
                SuiteAleatoire.main(args);
            } else if (choix == 3) {
                TableauEntiers.main(args);
            } else if (choix == 4) {
                TableauArrayList.main(args);
            } else if (choix == 5) {
                Exercice2_ArrayList.main(args);
            } else if (choix == 6) {
                Exercice2_HashMap.main(args);
            } else if (choix == 7) {
                Exercice3.main(args);
            } else if (choix == 8) {
                Exercice4.main(args);
            } else if (choix == 9) {
                System.out.println("Au revoir 👋");
                break;
            } else {
                System.out.println("Choix invalide ❌");
            }
        }
    }
}

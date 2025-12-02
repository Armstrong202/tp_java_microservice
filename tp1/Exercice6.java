import java.util.Scanner;

public class Exercice6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Compteur simple de 1 à N
        System.out.print("Entrez un nombre limite pour le compteur : ");
        int limite = sc.nextInt();
        System.out.println("Compteur de 1 à " + limite + " :");
        for (int i = 1; i <= limite; i++) {
            System.out.print(i + " ");
        }

        // Vérification pair/impair et affichage des 10 suivants
        System.out.print("\n\nEntrez un nombre pour tester pair/impair : ");
        int n = sc.nextInt();

        if (n % 2 == 0) {
            System.out.println("Nombre pair");
            for (int i = 0; i < 10; i++) {
                System.out.print((n + 2 * i) + " ");
            }
        } else {
            System.out.println("Nombre impair");
            for (int i = 0; i < 10; i++) {
                System.out.print((n + 2 * i) + " ");
            }
        }
    }
}

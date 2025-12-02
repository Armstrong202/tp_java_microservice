import java.util.Scanner;

public class Exercice4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le premier nombre : ");
        int a = sc.nextInt();
        System.out.print("Entrez le deuxième nombre : ");
        int b = sc.nextInt();

        if ((a > 0 && b > 0) || (a < 0 && b < 0)) {
            System.out.println("Produit positif");
        } else if (a == 0 || b == 0) {
            System.out.println("Produit nul");
        } else {
            System.out.println("Produit négatif");
        }
    }
}

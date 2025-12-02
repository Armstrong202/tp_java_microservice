import java.util.Scanner;

public class Exercice3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un mot : ");
        String mot = sc.nextLine();

        char premiere = mot.charAt(0);
        char derniere = mot.charAt(mot.length() - 1);

        System.out.println("Première lettre : " + premiere);
        System.out.println("Dernière lettre : " + derniere);
        System.out.println("Nombre de lettres : " + mot.length());
    }
}

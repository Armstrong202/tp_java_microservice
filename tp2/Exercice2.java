import java.util.Scanner;

public class Exercice2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez une phrase : ");
        String phrase = sc.nextLine();

        int longueur = phrase.length();

        if (longueur < 20) {
            System.out.println("Phrase courte");
        } else if (longueur >= 20 && longueur < 50) {
            System.out.println("Phrase moyenne");
        } else {
            System.out.println("Phrase longue");
        }
    }
}

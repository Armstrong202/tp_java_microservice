import java.util.Scanner;

public class Exercice4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez votre nom : ");
        String nom = sc.nextLine();
        System.out.print("Entrez votre prénom : ");
        String prenom = sc.nextLine();

        String nomMaj = nom.toUpperCase();
        String prenomFormat = prenom.substring(0,1).toUpperCase() + prenom.substring(1).toLowerCase();

        System.out.println(nomMaj + " (" + nom.length() + ")");
        System.out.println(prenomFormat + " (" + prenom.length() + ")");
    }
}

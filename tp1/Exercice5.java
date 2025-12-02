import java.util.Scanner;

public class Exercice5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la quantité d'articles : ");
        int qte = sc.nextInt();
        int prix;

        if (qte <= 10) {
            prix = 150;
        } else if (qte <= 49) {
            prix = 135;
        } else {
            prix = 110;
        }

        int montant = qte * prix;
        System.out.println("Quantité : " + qte + " | Prix unitaire : " + prix + "€ | Montant total : " + montant + "€");
    }
}

import java.util.Scanner;

public class TP {
    public static void main(String[] args) {
        // Vous pouvez appeler les méthodes ici ou laisser l'utilisateur choisir
        System.out.println("Choisissez un exercice (1-5): ");
        Scanner sc = new Scanner(System.in);
        int choix = sc.nextInt();
        switch (choix) {
            case 1:
                exercice1();
                break;
            case 2:
                exercice2();
                break;
            case 3:
                exercice3();
                break;
            case 4:
                exercice4();
                break;
            case 5:
                exercice5();
                break;
            default:
                System.out.println("Choix invalide.");
        }
        sc.close();
    }

    public static void exercice1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le premier entier: ");
        int a = sc.nextInt();
        System.out.print("Entrez le deuxième entier: ");
        int b = sc.nextInt();
        System.out.println("Somme: " + (a + b));
        System.out.println("Différence: " + (a - b));
        System.out.println("Produit: " + (a * b));
        sc.close();
    }

    public static void exercice2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez votre âge: ");
        int age = sc.nextInt();

        // Version 1: Moins de 26 ans
        if (age < 26) {
            System.out.println("Vous avez droit au tarif réduit.");
        } else {
            System.out.println("Vous n'avez pas droit au tarif réduit.");
        }

        // Version 2: Moins de 26 ans ou plus de 65 ans
        if (age < 26 || age > 65) {
            System.out.println("Vous avez droit au tarif réduit (version étendue).");
        } else {
            System.out.println("Vous n'avez pas droit au tarif réduit (version étendue).");
        }

        sc.close();
    }

    public static void exercice3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le numéro de département: ");
        int dept = sc.nextInt();

        if (dept < 1 || dept > 99) {
            System.out.println("Numéro de département invalide. Doit être entre 1 et 99.");
        } else {
            boolean ileDeFrance = (dept == 75 || dept == 77 || dept == 78 ||
                                   dept == 91 || dept == 92 || dept == 93 || dept == 94);
            if (ileDeFrance) {
                System.out.println("Vous habitez en Île-de-France.");
            } else {
                System.out.println("Vous n'habitez pas en Île-de-France.");
            }
        }

        sc.close();
    }

    public static void exercice4() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le premier nombre: ");
        double a = sc.nextDouble();
        System.out.print("Entrez le deuxième nombre: ");
        double b = sc.nextDouble();

        // Déterminer le signe sans calculer le produit
        boolean sameSign = (a >= 0 && b >= 0) || (a < 0 && b < 0);
        if (sameSign) {
            System.out.println("Le produit est positif.");
        } else {
            System.out.println("Le produit est négatif.");
        }

        sc.close();
    }

    public static void exercice5() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez la quantité d'articles: ");
        int quantite = sc.nextInt();

        double prixUnitaire;
        if (quantite <= 10) {
            prixUnitaire = 150;
        } else if (quantite <= 49) {
            prixUnitaire = 135;
        } else {
            prixUnitaire = 110;
        }

        double montantTotal = quantite * prixUnitaire;
        System.out.println("Quantité: " + quantite);
        System.out.println("Prix unitaire: " + prixUnitaire + " €");
        System.out.println("Montant total: " + montantTotal + " €");

        sc.close();
    }
}

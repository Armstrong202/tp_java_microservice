import java.util.Scanner;

public class Exercice9 {
    public static void carrePlein(int n) {
        for (int i = 0; i < n; i++) {
            System.out.println("*".repeat(n));
        }
    }

    public static void carreCreux(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == n-1 || j == 0 || j == n-1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void trianglePlein(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println("*".repeat(i));
        }
    }

    public static void triangleCreux(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i || i == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void pyramidePlein(int n) {
        for (int i = 0; i < n; i++) {
            System.out.println("*".repeat(2*i+1));
        }
    }

    public static void pyramideCreux(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2*i+1; j++) {
                if (j == 0 || j == 2*i || i == n-1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Menu Figures Géométriques ---");
            System.out.println("1. Carré");
            System.out.println("2. Triangle");
            System.out.println("3. Pyramide");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");

            int choix = sc.nextInt();

            if (choix == 1) {
                System.out.print("Entrez un nombre de lignes : ");
                int n = sc.nextInt();
                carre(n);
            } else if (choix == 2) {
                System.out.print("Entrez un nombre de lignes : ");
                int n = sc.nextInt();
                triangle(n);
            } else if (choix == 3) {
                System.out.print("Entrez un nombre de lignes : ");
                int n = sc.nextInt();
                pyramide(n);
            } else if (choix == 4) {
                System.out.println("Au revoir 👋");
                break;
            } else {
                System.out.println("Choix invalide ❌");
            }
        }
    }
}

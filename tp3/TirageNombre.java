import java.util.Scanner;

public class TirageNombre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Choisissez un nombre entre 1 et 100 : ");
        int cible = sc.nextInt();

        int tirage, coups = 0;
        do {
            tirage = 1 + (int)(Math.random() * 100); // nombre entre 1 et 100 inclus
            coups++;
        } while (tirage != cible);

        System.out.println("Nombre trouvé en " + coups + " tirages aléatoires !");
    }
}

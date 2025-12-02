import java.util.Scanner;

public class Exercice7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez un mot : ");
        String mot = sc.nextLine().toLowerCase();

        String inverse = new StringBuilder(mot).reverse().toString();

        if (mot.equals(inverse)) {
            System.out.println(mot + " est un palindrome ✅");
        } else {
            System.out.println(mot + " n'est pas un palindrome ❌");
        }
    }
}

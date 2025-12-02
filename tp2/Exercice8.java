import java.util.Scanner;

public class Exercice8 {
    public static int sommeChiffres(int n) {
        int somme = 0;
        String s = String.valueOf(n);
        for (int i = 0; i < s.length(); i++) {
            somme += Character.getNumericValue(s.charAt(i));
        }
        return somme;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez le premier nombre : ");
        int n1 = sc.nextInt();
        System.out.print("Entrez le deuxième nombre : ");
        int n2 = sc.nextInt();

        int s1 = sommeChiffres(n1);
        int s2 = sommeChiffres(n2);

        System.out.println("Somme des chiffres de " + n1 + " = " + s1);
        System.out.println("Somme des chiffres de " + n2 + " = " + s2);

        if (s1 == s2) {
            System.out.println("Ces deux nombres sont amis ✅");
        } else {
            System.out.println("Ces deux nombres ne sont pas amis ❌");
        }
    }
}

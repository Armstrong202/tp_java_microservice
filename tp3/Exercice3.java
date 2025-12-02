import java.util.*;

public class Exercice3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez une phrase : ");
        String phrase = sc.nextLine();

        String[] mots = phrase.split(" ");
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (String mot : mots) {
            int len = mot.length();
            freq.put(len, freq.getOrDefault(len, 0) + 1);
        }

        // Affichage trié par longueur
        List<Integer> longueurs = new ArrayList<>(freq.keySet());
        Collections.sort(longueurs);

        for (int len : longueurs) {
            System.out.println(len + " : " + freq.get(len));
        }
    }
}

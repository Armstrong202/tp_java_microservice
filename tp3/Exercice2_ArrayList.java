import java.util.ArrayList;

public class Exercice2_ArrayList {
    public static void main(String[] args) {
        ArrayList<String> pays = new ArrayList<>();
        ArrayList<Integer> population = new ArrayList<>();

        // Initialisation
        pays.add("France"); population.add(62);
        pays.add("Allemagne"); population.add(82);
        pays.add("Russie"); population.add(288);
        pays.add("USA"); population.add(200);
        pays.add("Chine"); population.add(1290);

        // 2. Pays avec population la plus faible
        int min = population.get(0);
        int indexMin = 0;
        for (int i = 1; i < population.size(); i++) {
            if (population.get(i) < min) {
                min = population.get(i);
                indexMin = i;
            }
        }
        System.out.println("Pays avec la population la plus faible : " + pays.get(indexMin) + " (" + min + " millions)");

        // 3. Pays avec population > 200 millions
        System.out.println("Pays avec population > 200 millions :");
        for (int i = 0; i < population.size(); i++) {
            if (population.get(i) > 200) {
                System.out.println(pays.get(i) + " (" + population.get(i) + " millions)");
            }
        }
    }
}

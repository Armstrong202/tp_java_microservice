import java.util.HashMap;
import java.util.Map;

public class Exercice2_HashMap {
    public static void main(String[] args) {
        HashMap<String, Integer> data = new HashMap<>();
        data.put("France", 62);
        data.put("Allemagne", 82);
        data.put("Russie", 288);
        data.put("USA", 200);
        data.put("Chine", 1290);

        // 2. Pays avec population la plus faible
        String paysMin = null;
        int min = Integer.MAX_VALUE;
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            if (entry.getValue() < min) {
                min = entry.getValue();
                paysMin = entry.getKey();
            }
        }
        System.out.println("Pays avec la population la plus faible : " + paysMin + " (" + min + " millions)");

        // 3. Pays avec population > 200 millions
        System.out.println("Pays avec population > 200 millions :");
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            if (entry.getValue() > 200) {
                System.out.println(entry.getKey() + " (" + entry.getValue() + " millions)");
            }
        }
    }
}

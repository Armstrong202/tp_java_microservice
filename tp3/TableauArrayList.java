import java.util.ArrayList;
import java.util.List;

public class TableauArrayList {
    public static void main(String[] args) {
        List<Integer> listEntier = new ArrayList<>();
        List<Integer> listPair = new ArrayList<>();
        List<Integer> listImpair = new ArrayList<>();

        // Initialisation
        for (int i = 0; i < 10; i++) {
            int val = (int)(Math.random() * 101);
            listEntier.add(val);
        }

        System.out.println("Liste entière : " + listEntier);

        // Calcul min, max, somme
        int somme = 0, min = listEntier.get(0), max = listEntier.get(0);
        for (int val : listEntier) {
            somme += val;
            if (val < min) min = val;
            if (val > max) max = val;

            if (val % 2 == 0) listPair.add(val);
            else listImpair.add(val);
        }

        System.out.println("Somme = " + somme);
        System.out.println("Min = " + min);
        System.out.println("Max = " + max);
        System.out.println("Pairs : " + listPair);
        System.out.println("Impairs : " + listImpair);
    }
}

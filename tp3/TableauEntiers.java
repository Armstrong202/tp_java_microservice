public class TableauEntiers {
    public static void main(String[] args) {
        int[] tabInt = new int[10];

        // Initialisation
        for (int i = 0; i < tabInt.length; i++) {
            tabInt[i] = (int)(Math.random() * 101); // entre 0 et 100 inclus
        }

        // Affichage
        System.out.print("Tableau : ");
        for (int val : tabInt) {
            System.out.print(val + " ");
        }
        System.out.println();

        // Calcul somme, produit, min, max
        int somme = 0, produit = 1, min = tabInt[0], max = tabInt[0];
        for (int val : tabInt) {
            somme += val;
            produit *= val;
            if (val < min) min = val;
            if (val > max) max = val;
        }

        System.out.println("Somme = " + somme);
        System.out.println("Produit = " + produit);
        System.out.println("Min = " + min);
        System.out.println("Max = " + max);

        // Séparer pairs et impairs
        int[] tabPair = new int[10];
        int[] tabImpair = new int[10];
        int iPair = 0, iImpair = 0;

        for (int val : tabInt) {
            if (val % 2 == 0) {
                tabPair[iPair++] = val;
            } else {
                tabImpair[iImpair++] = val;
            }
        }

        System.out.print("Pairs : ");
        for (int i = 0; i < iPair; i++) System.out.print(tabPair[i] + " ");
        System.out.println();

        System.out.print("Impairs : ");
        for (int i = 0; i < iImpair; i++) System.out.print(tabImpair[i] + " ");
        System.out.println();
    }
}

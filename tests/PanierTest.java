public class PanierTest {
    public static void main(String[] args) {

        Panier panier = new Panier();

        // Test 1 : Panier vide
        if (panier.totalTtc() != 0.0) {
            throw new AssertionError("Panier vide incorrect");
        }
        System.out.println("Test 1 : OK - Panier vide");

        // Test 2 : Ajout d'un produit
        panier.ajouter(10.0);

        if (Math.abs(panier.totalTtc() - 10.55) > 0.000001) {
            throw new AssertionError("Total TTC incorrect");
        }
        System.out.println("Test 2 : OK - Ajout d'un produit");

        // Test 3 : Ajout d'un deuxieme produit
        panier.ajouter(5.5);

        if (Math.abs(panier.totalTtc() - 16.35) > 0.000001) {
            throw new AssertionError("Total TTC incorrect");
        }
        System.out.println("Test 3 : OK - Plusieurs produits");

        // Test 4 : Arrondi au centime
        Panier panierArrondi = new Panier();
        panierArrondi.ajouter(10.99);

        if (Math.abs(panierArrondi.totalTtc() - 11.59) > 0.000001) {
            throw new AssertionError("Arrondi TTC incorrect");
        }
        System.out.println("Test 4 : OK - Arrondi au centime");

        System.out.println("Tous les tests du panier sont reussis !");
    }
}
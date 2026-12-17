public class StockTest {

    public static void main(String[] args) {

        Stock stock = new Stock();

        // Test 1 : Stock initial
        if (stock.quantite() != 0) {
            throw new AssertionError("Stock initial incorrect");
        }

        System.out.println("Test 1 : OK - Stock initial");

        // Test 2 : Entree de stock
        stock.entrer(10);

        if (stock.quantite() != 10) {
            throw new AssertionError("Entree de stock incorrecte");
        }

        System.out.println("Test 2 : OK - Entree de stock");

        // Test 3 : Sortie de stock
        stock.sortir(3);

        if (stock.quantite() != 7) {
            throw new AssertionError("Sortie de stock incorrecte");
        }

        System.out.println("Test 3 : OK - Sortie de stock");

	// Test 4 : Entree negative
	try {
    		stock.entrer(-5);
   		throw new AssertionError("Entree negative acceptee");

	} catch (IllegalArgumentException e) {
   		System.out.println("Test 4 : OK - Entree negative refusee");
	}

	// Test 5 : Entree nulle
	try {
    		stock.entrer(0);
    		throw new AssertionError("Entree nulle acceptee");

	} catch (IllegalArgumentException e) {
    		System.out.println("Test 5 : OK - Entree nulle refusee");
	}

// Test 6 : Sortie negative
try {
    stock.sortir(-5);

    throw new AssertionError("Sortie negative acceptee");

} catch (IllegalArgumentException e) {
    System.out.println("Test 6 : OK - Sortie negative refusee");
}

// Test 7 : Sortie nulle
try {
    stock.sortir(0);

    throw new AssertionError("Sortie nulle acceptee");

} catch (IllegalArgumentException e) {
    System.out.println("Test 7 : OK - Sortie nulle refusee");
}

// Test 8 : Stock insuffisant
try {
    stock.sortir(20);

    throw new AssertionError("Stock insuffisant non detecte");

} catch (IllegalArgumentException e) {
    System.out.println("Test 8 : OK - Stock insuffisant detecte");
}

// Test 9 : Conservation du stock
if (stock.quantite() != 7) {
    throw new AssertionError("Le stock a ete modifie par une operation invalide");
}

System.out.println("Test 9 : OK - Stock conserve");

System.out.println("Tous les tests du stock sont reussis !");
    }
}
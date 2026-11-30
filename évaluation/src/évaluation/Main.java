package évaluation;

public class Main {

    public static void main(String[] args) {

        // 1. Creation de deux clients
        Client c1 = new Client(1, "Alami", "Hamza");
        Client c2 = new Client(2, "Benali", "Sara");

        // 2. Creation de deux voitures et une moto
        Voiture v1 = new Voiture("12345-A-1", "Dacia", 300, 5);

        Voiture v2 = new Voiture("67890-B-2", "Renault", 400, 7);

        Moto m1 = new Moto("11223-C-3", "Yamaha", 150, 125);

        // 3. Tableau des vehicules
        Vehicule[] vehicules = {v1, v2, m1};

        // 4. Affichage des details
        System.out.println("===== LISTE DES VEHICULES =====");

        for (int i = 0; i < vehicules.length; i++) {

            System.out.println("\nVehicule " + (i + 1));

            vehicules[i].afficherDetails();

            System.out.println("----------------------");
        }

        // 5. Creation de trois locations
        Location l1 = new Location(c1, v1, 3);

        Location l2 = new Location(c2, v2, 2);

        Location l3 = new Location(c1, m1, 6);

        // 6. Tableau des locations
        Location[] locations = {l1, l2, l3};

        // 7. Affichage des recapitulatifs
        System.out.println("\n===== LISTE DES LOCATIONS =====");

        double total = 0;

        for (int i = 0; i < locations.length; i++) {

            System.out.println("\nLocation " + (i + 1));

            locations[i].afficherRecapitulatif();

            // 8. Calcul du montant total
            total += locations[i].calculerMontant();
        }

        System.out.println("\n===== TOTAL GENERAL =====");
        System.out.println("Montant total des locations : "
                           + total + " DH");
    }
}
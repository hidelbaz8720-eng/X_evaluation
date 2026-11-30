package évaluation;

public class Location {

    private Client client;
    private Vehicule vehicule;
    private int nbJours;

    public Location(Client client, Vehicule vehicule, int nbJours) {
        this.client = client;
        this.vehicule = vehicule;
        this.nbJours = nbJours;
    }

    public double calculerMontant() {
        return vehicule.calculerCout(nbJours);
    }

    public void afficherRecapitulatif() {

        System.out.println("----- RECAPITULATIF LOCATION -----");

        System.out.println("Client : " + client);

        System.out.println("Vehicule : ");
        vehicule.afficherDetails();

        System.out.println("Nombre de jours : " + nbJours);

        System.out.println("Montant total : "
                           + calculerMontant() + " DH");

        System.out.println("----------------------------------");
    }
}

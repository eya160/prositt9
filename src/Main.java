public class Main {
    public static void main(String[] args) {

        DepartementHashSet gestion = new DepartementHashSet();

        Departement d1 = new Departement(1, "IT", 25);
        Departement d2 = new Departement(2, "Finance", 10);
        Departement d3 = new Departement(3, "RH", 15);

        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);

        System.out.println("Liste des départements : ");
        gestion.afficherDepartements();

        System.out.println("\nRecherche Finance : " + gestion.rechercherDepartement("Finance"));

        System.out.println("\nTrie par ID :");
        gestion.trierDepartementsParId();

        System.out.println("\nTrie par Nom + Nombre employés :");
        gestion.trierDepartementsParNomEtNombreEmployes();
    }
}

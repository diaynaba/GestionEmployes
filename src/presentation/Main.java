package presentation;

import service.EmployeService;
import java.util.Scanner;

/**
 * Couche Présentation - point d'entrée du programme.
 * Seule couche qui interagit avec l'utilisateur.
 * package presentation
 */
public class Main {

    public static void main(String[] args) {

        EmployeService service = new EmployeService();
        Scanner scanner = new Scanner(System.in);
        int choix = 0;

        // Menu en boucle jusqu'à ce que l'utilisateur choisisse 5
        do {
            System.out.println("====== GESTION DES EMPLOYÉS ======");
            System.out.println("1. Ajouter un employé");
            System.out.println("2. Afficher tous les employés");
            System.out.println("3. Rechercher un employé par matricule");
            System.out.println("4. Afficher les statistiques");
            System.out.println("5. Quitter");
            System.out.println("==================================");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine(); // vider le buffer

            switch (choix) {
                case 1:
                    System.out.println("=== Ajout d'un employé ===");
                    System.out.print("Matricule   : ");
                    String matricule = scanner.nextLine();

                    System.out.print("Nom         : ");
                    String nom = scanner.nextLine();

                    System.out.print("Prénom      : ");
                    String prenom = scanner.nextLine();

                    System.out.print("Département : ");
                    String departement = scanner.nextLine();

                    System.out.print("Salaire brut: ");
                    double salaireBrut = scanner.nextDouble();
                    scanner.nextLine(); // vider le buffer

                    // Déléguer au service
                    service.inscrireEmploye(matricule, nom, prenom, departement, salaireBrut);
                    break;

                case 2:
                    service.afficherTousLesEmployes();
                    break;

                case 3:
                    System.out.println("=== Recherche ===");
                    System.out.print("Matricule à rechercher : ");
                    String mat = scanner.nextLine();
                    service.rechercherEtAfficher(mat);
                    break;

                case 4:
                    service.afficherStatistiques();
                    break;

                case 5:
                    System.out.println("Au revoir !");
                    break;

                default:
                    System.out.println("Choix invalide. Veuillez entrer un nombre entre 1 et 5.");
                    break;
            }

        } while (choix != 5);

        scanner.close();
    }
}
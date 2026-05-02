package repository;

import model.Employe;

/**
 * Couche Dépôt - gestion du stockage des employés.
 * Représente la source de données (base de données postgresql).
 * package repository
 */
public class EmployeRepository {

    // Tableau statique de taille maximale 10
    private Employe[] employes;
    private int nombre;
    private static final int TAILLE_MAX = 10;

    // Constructeur
    public EmployeRepository() {
        employes = new Employe[TAILLE_MAX];
        nombre = 0;
    }

    /**
     * Ajoute un employé à la liste
     * @param e l'employé à ajouter
     */
    public void ajouter(Employe e) {
        if (nombre >= TAILLE_MAX) {
            System.out.println("Erreur : le tableau est plein, impossible d'ajouter un nouvel employé.");
            return;
        }
        employes[nombre] = e;
        nombre++;
    }

    /**
     * Retourne tous les employés enregistrés
     * @return tableau des employés
     */
    public Employe[] listerTous() {
        Employe[] liste = new Employe[nombre];
        for (int i = 0; i < nombre; i++) {
            liste[i] = employes[i];
        }
        return liste;
    }

    /**
     * Recherche et retourne un employé par son matricule, ou null si non trouvé
     * @param matricule le matricule à rechercher
     * @return l'employé trouvé ou null
     */
    public Employe rechercherParMatricule(String matricule) {
        for (int i = 0; i < nombre; i++) {
            if (employes[i].getMatricule().equals(matricule)) {
                return employes[i];
            }
        }
        return null;
    }

    /**
     * Retourne le nombre total d'employés
     * @return nombre d'employés
     */
    public int compter() {
        return nombre;
    }
}
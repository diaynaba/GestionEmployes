package model;

/**
 * Classe représentant un employé de l'entreprise.
 * Couche Modèle - package model
 */
public class Employe {

    // Attributs privés
    private String matricule;
    private String nom;
    private String prenom;
    private String departement;
    private double salaireBrut;

    // Constructeur avec tous les paramètres
    public Employe(String matricule, String nom, String prenom, String departement, double salaireBrut) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.departement = departement;
        this.salaireBrut = salaireBrut;
    }

    // Getters (pas de setters)
    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getDepartement() {
        return departement;
    }

    public double getSalaireBrut() {
        return salaireBrut;
    }

    /**
     * Calcule le salaire net après déduction des charges sociales (22%)
     * @return salaire net
     */
    public double calculerSalaireNet() {
        double charges = salaireBrut * 0.22;
        return salaireBrut - charges;
    }

    /**
     * Affiche toutes les informations de l'employé de manière formatée
     */
    public void afficher() {
        double charges = salaireBrut * 0.22;
        double salaireNet = calculerSalaireNet();

        System.out.println("===== FICHE EMPLOYÉ =====");
        System.out.println("Matricule   : " + matricule);
        System.out.println("Nom         : " + nom);
        System.out.println("Prénom      : " + prenom);
        System.out.println("Département : " + departement);
        System.out.println("Salaire brut : " + (int) salaireBrut + " F");
        System.out.println("Charges (22%): " + (int) charges + " F");
        System.out.println("Salaire net  : " + (int) salaireNet + " F");
        System.out.println("=========================");
    }
}
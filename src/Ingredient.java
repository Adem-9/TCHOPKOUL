public class Ingredient {

    private String nom;
    private float prix;

    // Constructeur
    public Ingredient(String nom, float prix) {
        this.nom = nom;
        this.prix = prix;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public float getPrix() {
        return prix;
    }

    // Affichage de l'ingrédient
    @Override
    public String toString() {
        return nom + " (" + prix + " euros)";
    }
}
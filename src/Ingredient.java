public class Ingredient {

    private final String nom;
    private final float prix;

    // Constructeur
    public Ingredient(String nom, float prix) {

        // Vérification des données
        if (nom == null || nom.isBlank()
                || !Float.isFinite(prix) || prix < 0) {

            throw new IllegalArgumentException(
                    "Ingrédient incorrect");
        }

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

    // Affichage du nom de l'ingrédient
    @Override
    public String toString() {
        return nom;
    }
}
public abstract class Produit implements Achetable {

    private final String nom;
    private final String description;
    private final float prix;

    // Constructeur de la classe mère
    public Produit(String nom, String description, float prix) {

        if (nom == null || nom.isBlank()
                || description == null
                || !Float.isFinite(prix) || prix < 0) {

            throw new IllegalArgumentException(
                    "Produit incorrect");
        }

        this.nom = nom;
        this.description = description;
        this.prix = prix;
    }

    @Override
    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public float getPrix() {
        return prix;
    }

    // Affichage des informations du produit
    @Override
    public String toString() {

        return String.format("%s : %.2f € — %s",
                nom, prix, description);
    }
}
public class Dessert extends Produit {

    private final TypeDessert type;

    // Constructeur
    public Dessert(TypeDessert type, String nom,
                   String description, float prix) {

        super(nom, description, prix);

        if (type == null) {
            throw new IllegalArgumentException(
                    "Type incorrect");
        }

        this.type = type;
    }

    public TypeDessert getType() {
        return type;
    }

    // Le prix et l'affichage sont hérités de Produit
}
public class Accompagnement extends Produit {

    private final TypeAccompagnement type;

    // Constructeur
    public Accompagnement(TypeAccompagnement type,
                          String nom,
                          String description,
                          float prix) {

        super(nom, description, prix);

        if (type == null) {
            throw new IllegalArgumentException(
                    "Type incorrect");
        }

        this.type = type;
    }

    public TypeAccompagnement getType() {
        return type;
    }

    // Le prix et l'affichage sont hérités de Produit
}
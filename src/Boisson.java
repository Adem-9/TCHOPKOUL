public class Boisson extends Produit {

    private final TypeBoisson type;

    // Le prix S est hérité de Produit
    private final float prixM;
    private final float prixL;

    // Constructeur
    public Boisson(TypeBoisson type, String nom,
                   String description, float prixS,
                   float prixM, float prixL) {

        super(nom, description, prixS);

        if (type == null
                || !Float.isFinite(prixM)
                || !Float.isFinite(prixL)
                || prixM < 0 || prixL < 0) {

            throw new IllegalArgumentException(
                    "Boisson incorrecte");
        }

        this.type = type;
        this.prixM = prixM;
        this.prixL = prixL;
    }

    public TypeBoisson getType() {
        return type;
    }

    // Retourne le prix selon la taille choisie
    public float getPrix(TailleBoisson taille) {

        if (taille == null) {
            throw new IllegalArgumentException(
                    "Choisir une taille");
        }

        switch (taille) {

            case S:
                return getPrix();

            case M:
                return prixM;

            case L:
                return prixL;

            default:
                throw new IllegalArgumentException(
                        "Taille incorrecte");
        }
    }

    @Override
    public String toString() {

        return String.format(
                "%s — %s : S %.2f €, M %.2f €, L %.2f €",
                getNom(), getDescription(),
                getPrix(), prixM, prixL);
    }
}
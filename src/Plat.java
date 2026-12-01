import java.util.ArrayList;
import java.util.List;

public class Plat extends Produit {

    private final List<Ingredient> recette;
    private final List<Ingredient> supplementsAutorises;
    private final List<Ingredient> viandesAutorisees;
    private final List<Ingredient> saucesAutorisees;

    // Constructeur
    public Plat(String nom, String description, float prix,
                List<Ingredient> recette,
                List<Ingredient> supplements,
                List<Ingredient> viandes,
                List<Ingredient> sauces) {

        // Appel du constructeur de Produit
        super(nom, description, prix);

        // Création de copies non modifiables
        // pour protéger la recette originale
        this.recette = List.copyOf(recette);

        this.supplementsAutorises =
                List.copyOf(supplements);

        this.viandesAutorisees =
                List.copyOf(viandes);

        this.saucesAutorisees =
                List.copyOf(sauces);

        // Vérification de la recette de référence
        if (recette.isEmpty()
                || (!viandes.isEmpty()
                && !recette.contains(viandes.get(0)))
                || (!sauces.isEmpty()
                && !recette.contains(sauces.get(0)))) {

            throw new IllegalArgumentException(
                    "Recette de référence incorrecte");
        }
    }

    // Retourne une copie pour ne pas modifier la recette
    public List<Ingredient> getRecette() {
        return new ArrayList<>(recette);
    }

    public List<Ingredient> getSupplementsAutorises() {
        return new ArrayList<>(supplementsAutorises);
    }

    public List<Ingredient> getViandesAutorisees() {
        return new ArrayList<>(viandesAutorisees);
    }

    public List<Ingredient> getSaucesAutorisees() {
        return new ArrayList<>(saucesAutorisees);
    }

    @Override
    public String toString() {

        return super.toString()
                + " | Recette : " + recette
                + " | Viandes : " + viandesAutorisees
                + " | Sauces : " + saucesAutorisees;
    }
}
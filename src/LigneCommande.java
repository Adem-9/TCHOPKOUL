import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class LigneCommande {

    private Achetable article;
    private int quantite;

    private List<Ingredient> ingredientsAjoutes;
    private List<Ingredient> ingredientsRetires;

    // Constructeur
    public LigneCommande(Achetable article, int quantite) {

        if (article == null || quantite <= 0) {
            throw new IllegalArgumentException(
                    "Article ou quantité incorrecte");
        }

        this.article = article;
        this.quantite = quantite;

        ingredientsAjoutes = new ArrayList<>();
        ingredientsRetires = new ArrayList<>();
    }

    // Récupérer le plat à personnaliser
    private Plat getPlat() {

        if (article instanceof Plat) {
            return (Plat) article;
        }

        if (article instanceof Menu) {
            return ((Menu) article).getPlat();
        }

        throw new IllegalArgumentException(
                "Ce produit ne peut pas être personnalisé");
    }

    // Ajouter un ingrédient en supplément
    public void ajouterIngredient(Ingredient i) {

        getPlat();

        if (i == null) {
            throw new IllegalArgumentException(
                    "Ingrédient incorrect");
        }

        ingredientsAjoutes.add(i);
    }

    // Retirer un ingrédient
    public void retirerIngredient(Ingredient i) {

        Plat plat = getPlat();

        // Si l'ingrédient a été ajouté en supplément,
        // on annule d'abord ce supplément
        if (ingredientsAjoutes.remove(i)) {
            return;
        }

        // Nombre de portions dans la recette originale
        int quantiteInitiale =
                Collections.frequency(plat.getRecette(), i);

        // Nombre de portions déjà retirées
        int quantiteRetiree =
                Collections.frequency(ingredientsRetires, i);

        if (quantiteRetiree < quantiteInitiale) {

            ingredientsRetires.add(i);

        } else {

            throw new IllegalArgumentException(
                    "Cet ingrédient ne peut plus être retiré");
        }
    }

    // Calcul du prix des suppléments
    public float calculerSupplements() {

        float total = 0;

        for (Ingredient i : ingredientsAjoutes) {
            total += i.getPrix();
        }

        return total;
    }

    // Calcul du prix total de la ligne
    public float calculerSousTotal() {

        return (article.getPrix()
                + calculerSupplements()) * quantite;
    }

    // Getters
    public Achetable getArticle() {
        return article;
    }

    public int getQuantite() {
        return quantite;
    }

    // Affichage de la ligne de commande
    @Override
    public String toString() {

        return "\nArticle : " + article
                + "\nQuantité : " + quantite
                + "\nIngrédients ajoutés : " + ingredientsAjoutes
                + "\nIngrédients retirés : " + ingredientsRetires
                + "\nSous-total : "
                + calculerSousTotal() + " euros";
    }
}
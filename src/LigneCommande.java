import java.util.ArrayList;
import java.util.List;

public class LigneCommande {

    private final Achetable article;
    private int quantite;

    // Listes des personnalisations
    private final List<Ingredient> ingredientsAjoutes =
            new ArrayList<>();

    private final List<Ingredient> ingredientsRetires =
            new ArrayList<>();

    // Choix pour le plat principal
    private Ingredient viandeChoisie;
    private Ingredient sauceChoisie;

    // Choix des composants du menu
    private Boisson boissonChoisie;
    private TailleBoisson tailleBoisson;
    private Dessert dessertChoisi;
    private Accompagnement accompagnementChoisi;

    // Constructeur
    public LigneCommande(Achetable article, int quantite) {

        if (article == null) {
            throw new IllegalArgumentException(
                    "Article absent");
        }

        this.article = article;

        setQuantite(quantite);

        Plat plat = getPlat();

        if (plat != null) {

            // Sélection de la viande par défaut
            if (!plat.getViandesAutorisees().isEmpty()) {
                viandeChoisie =
                        plat.getViandesAutorisees().get(0);
            }

            // Sélection de la sauce par défaut
            if (!plat.getSaucesAutorisees().isEmpty()) {
                sauceChoisie =
                        plat.getSaucesAutorisees().get(0);
            }
        }
    }

    // Constructeur de copie
    // Permet de rendre chaque ligne indépendante
    public LigneCommande(LigneCommande autre) {

        this(autre.article, autre.quantite);

        ingredientsAjoutes.addAll(
                autre.ingredientsAjoutes);

        ingredientsRetires.addAll(
                autre.ingredientsRetires);

        viandeChoisie = autre.viandeChoisie;
        sauceChoisie = autre.sauceChoisie;
        boissonChoisie = autre.boissonChoisie;
        tailleBoisson = autre.tailleBoisson;
        dessertChoisi = autre.dessertChoisi;

        accompagnementChoisi =
                autre.accompagnementChoisi;
    }

    public Achetable getArticle() {
        return article;
    }

    public int getQuantite() {
        return quantite;
    }

    // Modification de la quantité
    public void setQuantite(int quantite) {

        if (quantite <= 0) {
            throw new IllegalArgumentException(
                    "Quantité positive obligatoire");
        }

        this.quantite = quantite;
    }

    // Récupère le plat à personnaliser
    public Plat getPlat() {

        // Cas d'un plat commandé individuellement
        if (article instanceof Plat) {
            return (Plat) article;
        }

        // Cas d'un plat compris dans un menu
        if (article instanceof Menu) {
            return ((Menu) article).getPlat();
        }

        return null;
    }

    // Choisir la viande et la sauce
    public void choisirOptions(Ingredient viande,
                               Ingredient sauce) {

        Plat plat = getPlat();

        if (plat == null
                || !ingredientsAjoutes.isEmpty()
                || !ingredientsRetires.isEmpty()) {

            throw new IllegalArgumentException(
                    "Choisir les options avant les personnalisations");
        }

        List<Ingredient> viandes =
                plat.getViandesAutorisees();

        List<Ingredient> sauces =
                plat.getSaucesAutorisees();

        // Vérification des choix autorisés
        if ((viandes.isEmpty()
                ? viande != null
                : !viandes.contains(viande))

                || (sauces.isEmpty()
                ? sauce != null
                : !sauces.contains(sauce))) {

            throw new IllegalArgumentException(
                    "Viande ou sauce non autorisée");
        }

        viandeChoisie = viande;
        sauceChoisie = sauce;
    }

    // Choix de la taille d'une boisson individuelle
    public void choisirTaille(TailleBoisson taille) {

        if (!(article instanceof Boisson)
                || taille == null) {

            throw new IllegalArgumentException(
                    "Taille de boisson incorrecte");
        }

        tailleBoisson = taille;
    }

    // Configuration des composants d'un menu
    public void configurerMenu(Boisson b,
                               TailleBoisson t,
                               Dessert d,
                               Accompagnement a) {

        if (!(article instanceof Menu)) {
            throw new IllegalArgumentException(
                    "Ce n'est pas un menu");
        }

        Menu menu = (Menu) article;

        // Vérifier tous les choix du client
        if (!menu.getBoissonsAutorisees().contains(b)
                || !menu.getTaillesAutorisees().contains(t)
                || !menu.getDessertsAutorises().contains(d)
                || !menu.getAccompagnementsAutorises()
                .contains(a)) {

            throw new IllegalArgumentException(
                    "Choix de menu non autorisé");
        }

        boissonChoisie = b;
        tailleBoisson = t;
        dessertChoisi = d;
        accompagnementChoisi = a;
    }

    // Construction de la recette personnalisée
    public List<Ingredient> getCompositionFinale() {

        Plat plat = getPlat();

        if (plat == null) {
            return new ArrayList<>();
        }

        // On récupère une copie de la recette originale
        List<Ingredient> composition = plat.getRecette();

        // Remplacement de la viande par celle choisie
        if (viandeChoisie != null) {

            composition.set(
                    composition.indexOf(
                            plat.getViandesAutorisees().get(0)),
                    viandeChoisie);
        }

        // Remplacement de la sauce
        if (sauceChoisie != null) {

            composition.set(
                    composition.indexOf(
                            plat.getSaucesAutorisees().get(0)),
                    sauceChoisie);
        }

        // Suppression des ingrédients retirés
        for (Ingredient i : ingredientsRetires) {
            composition.remove(i);
        }

        // Ajout des suppléments
        composition.addAll(ingredientsAjoutes);

        return composition;
    }

    // Ajouter un ingrédient en supplément
    public void ajouterIngredient(Ingredient i) {

        Plat plat = getPlat();

        if (plat == null
                || !plat.getSupplementsAutorises()
                .contains(i)) {

            throw new IllegalArgumentException(
                    "Supplément non autorisé");
        }

        // Chaque occurrence représente une portion
        ingredientsAjoutes.add(i);
    }

    // Retirer un ingrédient
    public void retirerIngredient(Ingredient i) {

        if (getPlat() == null
                || !getCompositionFinale().contains(i)) {

            throw new IllegalArgumentException(
                    "Ingrédient absent du plat");
        }

        // Si c'est un supplément, on annule son ajout
        // Sinon, on retire une portion de la recette
        if (!ingredientsAjoutes.remove(i)) {
            ingredientsRetires.add(i);
        }
    }

    // Vérifier que l'article est complet
    public boolean estConforme() {

        if (article instanceof Menu) {

            return boissonChoisie != null
                    && tailleBoisson != null
                    && dessertChoisi != null
                    && accompagnementChoisi != null;
        }

        // Une boisson doit obligatoirement avoir une taille
        return !(article instanceof Boisson)
                || tailleBoisson != null;
    }

    // Calculer le prix des ingrédients ajoutés
    public float calculerSupplements() {

        float total = 0;

        for (Ingredient i : ingredientsAjoutes) {
            total += i.getPrix();
        }

        // Arrondir à deux décimales
        return Math.round(total * 100) / 100f;
    }

    // Calculer le prix total de la ligne
    public float calculerSousTotal() {

        if (!estConforme()) {

            throw new IllegalArgumentException(
                    "Article incomplet");
        }

        float prix = article.getPrix();

        // Le prix d'une boisson dépend de sa taille
        if (article instanceof Boisson) {

            prix = ((Boisson) article)
                    .getPrix(tailleBoisson);
        }

        // Pour un menu, seuls les suppléments sont ajoutés
        return Math.round(
                (prix + calculerSupplements())
                        * quantite * 100) / 100f;
    }

    // Affichage détaillé de la ligne
    @Override
    public String toString() {

        String texte =
                quantite + " x " + article.getNom();

        if (article instanceof Boisson) {
            texte += " (" + tailleBoisson + ")";
        }

        // Affichage des composants du menu
        if (article instanceof Menu && estConforme()) {

            texte += "\n  Plat : " + getPlat().getNom();

            texte += "\n  Accompagnement : "
                    + accompagnementChoisi.getNom();

            texte += "\n  Boisson : "
                    + boissonChoisie.getNom()
                    + " (" + tailleBoisson + ")";

            texte += "\n  Dessert : "
                    + dessertChoisi.getNom();
        }

        // Affichage des personnalisations
        if (getPlat() != null) {

            texte += "\n  Composition : "
                    + getCompositionFinale();

            for (Ingredient i : ingredientsRetires) {

                texte += "\n  - " + i.getNom()
                        + " (gratuit)";
            }

            for (Ingredient i : ingredientsAjoutes) {

                texte += String.format(
                        "\n  + %s : %.2f € par article",
                        i.getNom(), i.getPrix());
            }
        }

        if (estConforme()) {

            texte += String.format(
                    "\n  Prix unitaire : %.2f €"
                            + " | Sous-total : %.2f €",
                    calculerSousTotal() / quantite,
                    calculerSousTotal());

        } else {

            texte += "\n  Article incomplet";
        }

        return texte;
    }
}
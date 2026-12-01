public class Menu implements Achetable {

    private TypeMenu type;
    private float prix;

    private Plat plat;
    private Boisson boisson;
    private Dessert dessert;

    // Constructeur
    public Menu(TypeMenu type, float prix,
                Plat plat, Boisson boisson, Dessert dessert) {

        this.type = type;
        this.prix = prix;
        this.plat = plat;
        this.boisson = boisson;
        this.dessert = dessert;
    }

    // Getters
    public TypeMenu getType() {
        return type;
    }

    @Override
    public float getPrix() {
        return prix;
    }

    public Plat getPlat() {
        return plat;
    }

    public Boisson getBoisson() {
        return boisson;
    }

    public Dessert getDessert() {
        return dessert;
    }

    // Affichage du menu
    @Override
    public String toString() {
        return "Menu : " + type
                + "\nPlat : " + plat
                + "\nBoisson : " + boisson
                + "\nDessert : " + dessert
                + "\nPrix : " + prix + " euros";
    }
}
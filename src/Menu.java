import java.util.ArrayList;
import java.util.List;

public class Menu implements Achetable {

    private final TypeMenu type;
    private final String nom;
    private final float prix;

    private final Plat plat;

    private final List<Boisson> boissonsAutorisees;
    private final List<Dessert> dessertsAutorises;
    private final List<Accompagnement> accompagnementsAutorises;
    private final List<TailleBoisson> taillesAutorisees;

    // Constructeur
    public Menu(TypeMenu type, String nom, float prix,
                Plat plat, List<Boisson> boissons,
                List<Dessert> desserts,
                List<Accompagnement> accompagnements,
                List<TailleBoisson> tailles) {

        // Vérification que le menu est correctement défini
        if (type == null || nom == null || nom.isBlank()
                || plat == null || !Float.isFinite(prix)
                || prix < 0 || boissons.isEmpty()
                || desserts.isEmpty()
                || accompagnements.isEmpty()
                || tailles.isEmpty()) {

            throw new IllegalArgumentException(
                    "Définition de menu incorrecte");
        }

        this.type = type;
        this.nom = nom;
        this.prix = prix;
        this.plat = plat;

        // Le menu référence les produits de la carte
        boissonsAutorisees = List.copyOf(boissons);
        dessertsAutorises = List.copyOf(desserts);

        accompagnementsAutorises =
                List.copyOf(accompagnements);

        taillesAutorisees = List.copyOf(tailles);
    }

    // Getters
    public TypeMenu getType() {
        return type;
    }

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public float getPrix() {
        return prix;
    }

    public Plat getPlat() {
        return plat;
    }

    public List<Boisson> getBoissonsAutorisees() {
        return new ArrayList<>(boissonsAutorisees);
    }

    public List<Dessert> getDessertsAutorises() {
        return new ArrayList<>(dessertsAutorises);
    }

    public List<Accompagnement> getAccompagnementsAutorises() {
        return new ArrayList<>(accompagnementsAutorises);
    }

    public List<TailleBoisson> getTaillesAutorisees() {
        return new ArrayList<>(taillesAutorisees);
    }

    // Affichage du menu
    @Override
    public String toString() {

        return String.format(
                "%s : %.2f € | %s + accompagnement"
                        + " + boisson + dessert au choix",
                nom, prix, plat.getNom());
    }
}
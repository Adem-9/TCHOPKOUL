import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;

public class Restaurant {

    private final String nom;

    private final List<Achetable> carte;

    // Toutes les commandes validées
    private final List<Commande> historique =
            new ArrayList<>();

    // Commandes en attente d'être servies
    private final Queue<Commande> fileAttente =
            new LinkedList<>();

    // Première commande numérotée 1
    private int prochainNumero = 1;

    // Constructeur
    public Restaurant(String nom, List<Achetable> carte) {

        this.nom = nom;
        this.carte = List.copyOf(carte);
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public List<Achetable> getCarte() {
        return new ArrayList<>(carte);
    }

    public List<Commande> getFileAttente() {
        return new ArrayList<>(fileAttente);
    }

    // Valider une commande
    public void validerCommande(Commande c) {

        if (c == null) {

            throw new IllegalArgumentException(
                    "Commande absente");
        }

        // Vérifier que les articles appartiennent à la carte
        for (LigneCommande l : c.getLignes()) {

            if (!carte.contains(l.getArticle())) {

                throw new IllegalArgumentException(
                        "Article hors carte");
            }
        }

        // Attribuer automatiquement un numéro
        c.valider(prochainNumero);

        prochainNumero++;

        // Ajouter la commande à l'historique
        historique.add(c);

        // Ajouter la commande à la file d'attente
        fileAttente.add(c);
    }

    // Rechercher une commande par son numéro
    public Commande rechercherCommande(int numero) {

        for (Commande c : historique) {

            if (c.getNumero() == numero) {
                return c;
            }
        }

        throw new IllegalArgumentException(
                "Numéro de commande inexistant");
    }

    // Servir la commande la plus ancienne
    public Commande servirCommande() {

        // peek récupère la première commande
        Commande c = fileAttente.peek();

        if (c == null) {

            throw new IllegalArgumentException(
                    "File d'attente vide");
        }

        c.servir();

        // poll retire la première commande de la file
        fileAttente.poll();

        return c;
    }
}
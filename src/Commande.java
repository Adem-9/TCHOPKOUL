import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Commande {

    // Le numéro est égal à 0 avant validation
    private int numero;

    private final String nomClient;
    private LocalDateTime date;
    private final ModeCommande mode;

    private EtatCommande etat = EtatCommande.EN_COURS;

    private final List<LigneCommande> lignes =
            new ArrayList<>();

    // Constructeur
    public Commande(String nomClient, ModeCommande mode) {

        if (nomClient == null
                || nomClient.isBlank()
                || mode == null) {

            throw new IllegalArgumentException(
                    "Nom et mode obligatoires");
        }

        this.nomClient = nomClient;
        this.mode = mode;
    }

    // Getters
    public int getNumero() {
        return numero;
    }

    public String getNomClient() {
        return nomClient;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public ModeCommande getMode() {
        return mode;
    }

    public EtatCommande getEtat() {
        return etat;
    }

    // Retourne une copie indépendante des lignes
    public List<LigneCommande> getLignes() {

        List<LigneCommande> copie = new ArrayList<>();

        for (LigneCommande l : lignes) {

            copie.add(new LigneCommande(l));
        }

        return copie;
    }

    // Vérifier si la commande peut être modifiée
    private void verifierModifiable() {

        if (etat != EtatCommande.EN_COURS) {

            throw new IllegalArgumentException(
                    "Commande non modifiable");
        }
    }

    // Ajouter un article au panier
    public void ajouterLigne(LigneCommande l) {

        verifierModifiable();

        if (l == null || !l.estConforme()) {

            throw new IllegalArgumentException(
                    "Article incomplet");
        }

        // Création d'une copie indépendante
        lignes.add(new LigneCommande(l));
    }

    // Vérifier l'existence d'une ligne
    private void verifierIndex(int index) {

        if (index < 0 || index >= lignes.size()) {

            throw new IllegalArgumentException(
                    "Ligne inexistante");
        }
    }

    // Supprimer une ligne du panier
    public void supprimerLigne(int index) {

        verifierModifiable();
        verifierIndex(index);

        lignes.remove(index);
    }

    // Modifier la quantité d'une ligne
    public void modifierQuantite(int index, int quantite) {

        verifierModifiable();
        verifierIndex(index);

        lignes.get(index).setQuantite(quantite);
    }

    // Calculer le prix total de la commande
    public float calculerTotal() {

        float total = 0;

        for (LigneCommande l : lignes) {

            total += l.calculerSousTotal();
        }

        return Math.round(total * 100) / 100f;
    }

    // Validation de la commande
    // Cette méthode est appelée par Restaurant
    void valider(int numero) {

        verifierModifiable();

        if (lignes.isEmpty() || numero <= 0) {

            throw new IllegalArgumentException(
                    "Commande vide ou numéro incorrect");
        }

        this.numero = numero;

        // Enregistrement de la date et de l'heure
        date = LocalDateTime.now();

        etat = EtatCommande.VALIDEE;
    }

    // Abandonner la commande
    public void abandonner() {

        verifierModifiable();

        etat = EtatCommande.ABANDONNEE;
    }

    // Indiquer que la commande a été servie
    void servir() {

        if (etat != EtatCommande.VALIDEE) {

            throw new IllegalArgumentException(
                    "Commande non validée");
        }

        etat = EtatCommande.SERVIE;
    }

    // Génération du ticket de caisse
    public String genererTicket(String nomRestaurant) {

        if (etat != EtatCommande.VALIDEE
                && etat != EtatCommande.SERVIE) {

            throw new IllegalArgumentException(
                    "Ticket disponible après validation");
        }

        return "========== " + nomRestaurant
                + " ==========\n"

                + "Commande n° " + numero

                + "\nDate : "
                + date.format(
                DateTimeFormatter.ofPattern(
                        "dd/MM/yyyy HH:mm:ss"))

                + "\nClient : " + nomClient
                + " | " + mode

                + "\n--------------------------------\n"

                + toString()

                + "\nMerci et à bientôt !";
    }

    // Affichage du panier
    @Override
    public String toString() {

        String texte = "";

        if (lignes.isEmpty()) {
            texte = "Panier vide\n";
        }

        for (int i = 0; i < lignes.size(); i++) {

            texte += (i + 1) + ". "
                    + lignes.get(i) + "\n";
        }

        return texte + String.format(
                "TOTAL : %.2f €", calculerTotal());
    }
}
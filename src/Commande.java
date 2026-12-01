import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class Commande {

    private int numero;
    private Date date;

    private List<LigneCommande> lignes;

    // Constructeur
    public Commande(int numero) {

        this.numero = numero;
        this.date = new Date();

        lignes = new ArrayList<>();
    }

    // Ajouter une ligne à la commande
    public void ajouterLigne(LigneCommande l) {

        if (l == null) {
            throw new IllegalArgumentException(
                    "Ligne de commande incorrecte");
        }

        lignes.add(l);
    }

    // Calculer le prix total de la commande
    public float calculerTotal() {

        float total = 0;

        for (LigneCommande l : lignes) {

            total += l.calculerSousTotal();
        }

        return total;
    }

    // Getters
    public int getNumero() {
        return numero;
    }

    public Date getDate() {
        return date;
    }

    // Affichage de la commande
    @Override
    public String toString() {

        String texte = "";

        texte += "============================\n";
        texte += "         TCHOP KOUL         \n";
        texte += "============================\n";

        texte += "Commande numéro : " + numero + "\n";
        texte += "Date : " + date + "\n";

        for (LigneCommande l : lignes) {

            texte += l.toString() + "\n";
            texte += "----------------------------\n";
        }

        texte += "TOTAL : "
                + calculerTotal() + " euros\n";

        texte += "============================\n";

        return texte;
    }
}
package bowling;

/**
 * Représente un tour normal (frame) dans une partie de bowling.
 * Un tour normal comporte 1 ou 2 lancers et connaît son tour suivant
 * pour calculer les bonus (strike/spare).
 */
public class Tour {

    protected int numero;
    protected int quillesAbattuesLancer1 = 0;
    protected int quillesAbattuesLancer2 = 0;
    protected int boulesLancees = 0;

    protected Tour suivant;

    // Constructeur utilisé uniquement par l’héritage
    protected Tour() {}

    /**
     * Crée un tour normal.
     *
     * @param number numéro du tour (1 à 9)
     * @param next tour suivant (obligatoire)
     */
    public Tour(int number, Tour next) {
        if (number < 1 || number > 9) {
            throw new IllegalArgumentException("Un tour normal doit être numéroté entre 1 et 9.");
        }
        if (next == null) {
            throw new IllegalArgumentException("Un tour normal doit obligatoirement avoir un tour suivant.");
        }

        this.numero = number;
        this.suivant = next;
    }

    /** @return nombre de lancers effectués dans ce tour */
    public int getBoulesLancees() {
        return boulesLancees;
    }

    /** @return numéro du tour */
    public int getNumero() {
        return numero;
    }

    /**
     * @return vrai si le tour est fini :
     *         - strike → fini immédiatement
     *         - sinon → 2 lancers
     */
    public boolean estTermine() {
        return estUnStrike() || (boulesLancees == 2);
    }

    /**
     * Enregistre un lancer.
     *
     * @param quilles nombre de quilles abattues
     */
    void enregistreLancer(int quilles) {
        if (quilles < 0) {
            throw new IllegalArgumentException("Le nombre de quilles abattues ne peut pas être négatif.");
        }
        if (boulesLancees == 2) {
            throw new IllegalStateException("Impossible : ce tour comporte déjà 2 lancers.");
        }
        if (boulesLancees == 1 && quillesAbattuesLancer1 + quilles > 10) {
            throw new IllegalArgumentException("La somme des quilles d'un tour normal ne peut pas dépasser 10.");
        }

        boulesLancees++;

        if (boulesLancees == 1) {
            quillesAbattuesLancer1 = quilles;
        } else {
            quillesAbattuesLancer2 = quilles;
        }
    }

    /** @return vrai si le tour est un strike */
    boolean estUnStrike() {
        return quillesAbattuesLancer1 == 10;
    }

    /** @return vrai si le tour est un spare */
    boolean estUnSpare() {
        return (quillesAbattuesLancer1 + quillesAbattuesLancer2) == 10;
    }

    /**
     * Bonus du spare : nombre de quilles du premier lancer du tour suivant.
     */
    int bonusPourSpare() {
        return quillesAbattuesLancer1;
    }

    /**
     * Bonus du strike :
     * - si le suivant est un strike : 10 + premier lancer du tour d'après
     * - sinon : somme des deux lancers du prochain tour
     */
    int bonusPourStrike() {
        if (estUnStrike()) {
            return quillesAbattuesLancer1 + suivant.bonusPourSpare();
        }
        return quillesAbattuesLancer1 + quillesAbattuesLancer2;
    }

    /**
     * Calcule le score cumulé à partir de ce tour.
     */
    int scoreCumule() {
        int scoreTour;

        if (estUnStrike()) {
            scoreTour = 10 + suivant.bonusPourStrike();
        } else if (estUnSpare()) {
            scoreTour = 10 + suivant.bonusPourSpare();
        } else {
            scoreTour = quillesAbattuesLancer1 + quillesAbattuesLancer2;
        }

        return scoreTour + suivant.scoreCumule();
    }

    /** @return le tour suivant */
    Tour getSuivant() {
        return suivant;
    }

    @Override
    public String toString() {
        return "Tour " + numero +
                " | Lancer 1: " + quillesAbattuesLancer1 +
                ", Lancer 2: " + quillesAbattuesLancer2;
    }
}

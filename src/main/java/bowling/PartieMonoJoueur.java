package bowling;


public class PartieMonoJoueur {

    private final Tour premierTour;   // Le premier tour de la partie
    private Tour tourCourant;         // Le tour actuellement en cours

   
    public PartieMonoJoueur() {
        tourCourant = new DernierTour();

        for (int numero = 9; numero > 0; numero--) {
            tourCourant = new Tour(numero, tourCourant);
        }

        premierTour = tourCourant;  
    }

    /**
     * Enregistre un lancer du joueur.
     *
     * @param nombreDeQuillesAbattues 
     * @return 
     * @throws IllegalStateException 
     */
    public boolean enregistreLancer(int nombreDeQuillesAbattues) {
        if (estTerminee()) {
            throw new IllegalStateException("Impossible : la partie est déjà terminée.");
        }

        tourCourant.enregistreLancer(nombreDeQuillesAbattues);
        if (tourCourant.estTermine()) {
            tourCourant = tourCourant.getSuivant();
        }

        if (estTerminee()) {
            return false;
        }

        return tourCourant.getBoulesLancees() > 0;
    }

    public int score() {
        return premierTour.scoreCumule();
    }

    /**
     * Indique si la partie est terminée.
     *
     * @return true si les 10 tours sont terminés, false sinon
     */
    public boolean estTerminee() {
        return tourCourant == null;
    }

    /**
     * Retourne le numéro du tour en cours.
     *
     * @return numéro du tour [1..10], ou 0 si la partie est terminée
     */
    public int numeroTourCourant() {
        return estTerminee() ? 0 : tourCourant.getNumero();
    }

    /**
     * Retourne le numéro du prochain lancer dans le tour en cours.
     *
     * @return numéro de la boule [1..3], ou 0 si la partie est terminée
     */
    public int numeroProchainLancer() {
        return estTerminee() ? 0 : tourCourant.getBoulesLancees() + 1;
    }
}

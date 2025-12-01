package bowling;
public interface IPartieMultiJoueurs {

    /**
     * @param nomsDesJoueurs 
     * @return 
     * @throws IllegalArgumentException 
     */
    String demarreNouvellePartie(String[] nomsDesJoueurs) throws IllegalArgumentException;

    
    String enregistreLancer(int nombreDeQuillesAbattues) throws IllegalStateException;

    /**
     * 
     *
     * @param nomDuJoueur 
     * @return
     * @throws IllegalArgumentException 
     */
    int scorePour(String nomDuJoueur) throws IllegalArgumentException;
}

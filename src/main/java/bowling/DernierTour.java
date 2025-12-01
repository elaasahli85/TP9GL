package bowling;
class DernierTour extends Tour {

    private int quillesTroisiemeLancer = 0;

    DernierTour() {
        this.numero = 10;
        this.suivant = null; 
    }

    @Override
    void enregistreLancer(int quillesAbattues) {
        if (quillesAbattues < 0) {
            throw new IllegalArgumentException("Le nombre de quilles abattues ne peut pas être négatif");
        }

        boulesLancees++;

        switch (boulesLancees) {
            case 1:
                quillesAbattuesLancer1 = quillesAbattues;
                break;

            case 2:
                if (!estUnStrike() && quillesAbattuesLancer1 + quillesAbattues > 10) {
                    throw new IllegalArgumentException("Total des deux premiers lancers ne peut pas dépasser 10 (sauf strike)");
                }
                quillesAbattuesLancer2 = quillesAbattues;
                break;

            case 3:
                quillesTroisiemeLancer = quillesAbattues;
                break;

            default:
                throw new IllegalStateException("Impossible d'enregistrer plus de trois lancers dans le dernier tour");
        }
    }

    @Override
    int bonusPourStrike() {
        return (quillesAbattuesLancer1) +
               (boulesLancees > 1 ? quillesAbattuesLancer2 : 0);
    }

    @Override
    int scoreCumule() {
        return quillesAbattuesLancer1 + quillesAbattuesLancer2 + quillesTroisiemeLancer;
    }

    @Override
    public boolean estTermine() {
        if (estUnStrike() || estUnSpare()) {
            return boulesLancees == 3;
        }
        return boulesLancees == 2;
    }

    @Override
    public String toString() {
        return "DernierTour{" +
                "1er=" + quillesAbattuesLancer1 +
                ", 2e=" + quillesAbattuesLancer2 +
                ", 3e=" + quillesTroisiemeLancer +
                '}';
    }
}

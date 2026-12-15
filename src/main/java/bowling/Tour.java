package bowling;
import java.util.ArrayList;
import java.util.List;

public class Tour {
	private static final int NOMBRE_QUILLES = 10;
    private final boolean dernierTour;
	private final List<Integer> lancers = new ArrayList<>();

    /**
     * @param dernierTour 
	 */
    	public Tour(boolean dernierTour) {
		this.dernierTour = dernierTour;
	}
    /**
	 * Enregistre un lancer dans ce tour.
	 *
	 * @param quilles nombre de quilles abattues
	 * @throws IllegalArgumentException si le nombre est impossible
	 * @throws IllegalStateException    si le tour est déjà terminé
	 */
    public void enregistre(int quilles) {
		if (estTermine()) {
			throw new IllegalStateException("Le tour est terminé");
		}
		if (quilles < 0 || quilles > quillesDebout()) {
			throw new IllegalArgumentException("Nombre de quilles impossible : " + quilles);
		}
		lancers.add(quilles);
	}
    
    /**
     * @return 
     */
    /**
	 * @return le nombre de quilles encore debout avant le prochain lancer
	 */
	private int quillesDebout() {
		int debout = NOMBRE_QUILLES;
		for (int quilles : lancers) {
			debout -= quilles;
			if (debout == 0) {
				debout = NOMBRE_QUILLES; 
			}
		}
		return debout;
	}

	public boolean estStrike() {
		return !lancers.isEmpty() && lancers.get(0) == NOMBRE_QUILLES;
	}

	public boolean estSpare() {
		return !estStrike() && lancers.size() >= 2
				&& lancers.get(0) + lancers.get(1) == NOMBRE_QUILLES;
	}

	/**
	 * @return vrai si le joueur n'a plus de lancer à faire dans ce tour
	 */
	public boolean estTermine() {
		if (dernierTour) {
			if (lancers.size() == 3) {
				return true;
			}
			return lancers.size() == 2 && !estStrike() && !estSpare();
		}
		return estStrike() || lancers.size() == 2;
	}

	public int nombreDeLancers() {
		return lancers.size();
	}

	/**
	 * Calcule les points de ce tour.
	 *
	 * @param lancersSuivants 
	 * @return 
	 */
	public int score(List<Integer> lancersSuivants) {
		int total = 0;
		for (int quilles : lancers) {
			total += quilles;
		}
		if (!dernierTour) {
			if (estStrike()) {
				total += valeur(lancersSuivants, 0) + valeur(lancersSuivants, 1);
			} else if (estSpare()) {
				total += valeur(lancersSuivants, 0);
			}
		}
		return total;
	}

	private int valeur(List<Integer> liste, int indice) {
		return indice < liste.size() ? liste.get(indice) : 0;
	}

	/**
	 * @return la liste des lancers de ce tour
	 */
	public List<Integer> getLancers() {
		return new ArrayList<>(lancers);
	}



    
}

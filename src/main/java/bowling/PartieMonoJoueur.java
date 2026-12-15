package bowling;

import java.util.ArrayList;
import java.util.List;

/**
 * Cette classe a pour but d'enregistrer le nombre de quilles abattues lors des
 * lancers successifs d'<b>un seul et même</b> joueur, et de calculer le score
 * final de ce joueur
 */
public class PartieMonoJoueur {
	private static final int NOMBRE_DE_TOURS = 10;

	private final List<Tour> tours = new ArrayList<>();
	/** Indice (de 0 à 9) du tour en cours ; vaut 10 quand la partie est finie */
	private int indiceTourCourant = 0;


	/**
	 * Constructeur
	 */
	public PartieMonoJoueur() {
		for (int i = 1; i <= NOMBRE_DE_TOURS; i++) {
			tours.add(new Tour(i == NOMBRE_DE_TOURS));
		}
	}

	/**
	 * Cette méthode doit être appelée à chaque lancer de boule
	 *
	 * @param nombreDeQuillesAbattues le nombre de quilles abattues lors de ce lancer
	 * @throws IllegalStateException si la partie est terminée
	 * @return vrai si le joueur doit lancer à nouveau pour continuer son tour, faux sinon	
	 */
	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
		if (estTerminee()) {
			throw new IllegalStateException("La partie est terminée");
		}
		Tour tour = tours.get(indiceTourCourant);
		tour.enregistre(nombreDeQuillesAbattues);
		if (tour.estTermine()) {
			indiceTourCourant++;
			return false;
		}
		return true;	}

	/**
	 * Cette méthode donne le score du joueur.
	 * Si la partie n'est pas terminée, on considère que les lancers restants
	 * abattent 0 quille.
	 * @return Le score du joueur
	 */
	public int score() {
		int total = 0;
		for (int i = 0; i < tours.size(); i++) {
			total += tours.get(i).score(lancersApres(i));
		}
		return total;	}

	/**
	 * @return vrai si la partie est terminée pour ce joueur, faux sinon
	 */
	private List<Integer> lancersApres(int indiceTour) {
		List<Integer> suivants = new ArrayList<>();
		for (int i = indiceTour + 1; i < tours.size(); i++) {
			suivants.addAll(tours.get(i).getLancers());
		}
		return suivants;
	}
	public boolean estTerminee() {
		return indiceTourCourant == NOMBRE_DE_TOURS;
	}


	/**
	 * @return Le numéro du tour courant [1..10], ou 0 si le jeu est fini
	 */
	public int numeroTourCourant() {
		if (estTerminee()) {
			return 0;
		}
		return indiceTourCourant + 1;
	}

	/**
	 * @return Le numéro du prochain lancer pour tour courant [1..3], ou 0 si le jeu
	 *         est fini
	 */
	public int numeroProchainLancer() {
		if (estTerminee()) {
			return 0;

		}
		return tours.get(indiceTourCourant).nombreDeLancers() + 1;}


}

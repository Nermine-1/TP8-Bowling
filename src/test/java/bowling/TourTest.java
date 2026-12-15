package bowling;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class TourTest {

	@Test
	void strikeTermineLeTour() {
		Tour tour = new Tour(false);
		tour.enregistre(10);
		assertTrue(tour.estStrike());
		assertTrue(tour.estTermine());
	}

	@Test
	void spareApresDeuxLancers() {
		Tour tour = new Tour(false);
		tour.enregistre(4);
		assertFalse(tour.estTermine());
		tour.enregistre(6);
		assertTrue(tour.estSpare());
		assertFalse(tour.estStrike());
		assertTrue(tour.estTermine());
	}

	@Test
	void tourOuvert() {
		Tour tour = new Tour(false);
		tour.enregistre(3);
		tour.enregistre(4);
		assertFalse(tour.estSpare());
		assertEquals(7, tour.score(List.of(10, 10)));
	}

	@Test
	void scoreStrikeEtSpareAvecBonus() {
		Tour strike = new Tour(false);
		strike.enregistre(10);
		assertEquals(10 + 3 + 4, strike.score(List.of(3, 4, 5)));
		assertEquals(10, strike.score(List.of())); // lancers pas encore faits

		Tour spare = new Tour(false);
		spare.enregistre(5);
		spare.enregistre(5);
		assertEquals(10 + 3, spare.score(List.of(3, 4)));
	}

	@Test
	void tropDeQuillesInterdit() {
		Tour tour = new Tour(false);
		tour.enregistre(7);
		assertThrows(IllegalArgumentException.class, () -> tour.enregistre(4));
	}

	@Test
	void quillesNegativesInterdites() {
		Tour tour = new Tour(false);
		assertThrows(IllegalArgumentException.class, () -> tour.enregistre(-1));
	}

	@Test
	void plusDeDixQuillesInterdit() {
		Tour tour = new Tour(false);
		assertThrows(IllegalArgumentException.class, () -> tour.enregistre(11));
	}

	@Test
	void lancerDansTourTermineInterdit() {
		Tour tour = new Tour(false);
		tour.enregistre(10);
		assertThrows(IllegalStateException.class, () -> tour.enregistre(1));
	}

	@Test
	void dernierTourSansBonusFaitDeuxLancers() {
		Tour tour = new Tour(true);
		tour.enregistre(3);
		tour.enregistre(4);
		assertTrue(tour.estTermine());
		assertEquals(2, tour.nombreDeLancers());
	}

	@Test
	void dernierTourSpareDonneTroisLancers() {
		Tour tour = new Tour(true);
		tour.enregistre(6);
		tour.enregistre(4);
		assertFalse(tour.estTermine());
		tour.enregistre(10); // les quilles ont été remises
		assertTrue(tour.estTermine());
		assertEquals(20, tour.score(List.of()));
	}

	@Test
	void dernierTourStrikeDonneTroisLancers() {
		Tour tour = new Tour(true);
		tour.enregistre(10);
		tour.enregistre(10);
		assertFalse(tour.estTermine());
		tour.enregistre(10);
		assertTrue(tour.estTermine());
		assertEquals(30, tour.score(List.of()));
	}

	@Test
	void dernierTourStrikePuisQuillesRestantes() {
		Tour tour = new Tour(true);
		tour.enregistre(10);
		tour.enregistre(4);
		assertThrows(IllegalArgumentException.class, () -> tour.enregistre(7));
		tour.enregistre(6);
		assertEquals(20, tour.score(List.of()));
	}
}
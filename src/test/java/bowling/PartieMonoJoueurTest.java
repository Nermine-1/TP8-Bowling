package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PartieMonoJoueurTest {

	private PartieMonoJoueur partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMonoJoueur();
	}

	private void lancerPlusieurs(int n, int quilles) {
		for (int i = 0; i < n; i++) {
			partie.enregistreLancer(quilles);
		}
	}

	@Test
	void scoreAuDebutEstZero() {
		assertEquals(0, partie.score());
		assertFalse(partie.estTerminee());
	}

	@Test
	void spareAuDernierTour() {
		lancerPlusieurs(18, 0);
		partie.enregistreLancer(7);
		assertTrue(partie.enregistreLancer(3)); // spare : il reste un lancer
		assertEquals(3, partie.numeroProchainLancer());
		assertFalse(partie.enregistreLancer(5));
		assertTrue(partie.estTerminee());
		assertEquals(15, partie.score());
	}

	@Test
	void strikeAuDernierTour() {
		lancerPlusieurs(18, 0);
		assertTrue(partie.enregistreLancer(10));
		assertTrue(partie.enregistreLancer(10));
		assertFalse(partie.enregistreLancer(10));
		assertEquals(30, partie.score());
		assertEquals(0, partie.numeroTourCourant());
		assertEquals(0, partie.numeroProchainLancer());
	}

	@Test
	void lancerApresLaFinInterdit() {
		lancerPlusieurs(12, 10);
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(0));
	}

	@Test
	void numeroDeLancerAuDernierTour() {
		lancerPlusieurs(18, 0);
		assertEquals(10, partie.numeroTourCourant());
		assertEquals(1, partie.numeroProchainLancer());
		partie.enregistreLancer(10);
		assertEquals(2, partie.numeroProchainLancer());
		partie.enregistreLancer(10);
		assertEquals(3, partie.numeroProchainLancer());
	}

	@Test
	void quillesImpossiblesRefusees() {
		partie.enregistreLancer(6);
		assertThrows(IllegalArgumentException.class, () -> partie.enregistreLancer(5));
	}

	@Test
	void troisStrikesPuisRigole() {
		lancerPlusieurs(3, 10);
		lancerPlusieurs(14, 0);
		assertEquals(60, partie.score());
	}

	@Test
	void partieAvecSparesPartout() {
		lancerPlusieurs(21, 5); // 10 tours de spare, dernier lancer à 5
		assertTrue(partie.estTerminee());
		assertEquals(150, partie.score());
	}
}

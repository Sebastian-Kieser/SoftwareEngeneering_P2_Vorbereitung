package prakt.laufstrecke.test;

import prakt.lausfstrecke.code.*;
import org.junit.Before;
import org.junit.Test;
import prakt.lausfstrecke.code.*;

import static org.junit.Assert.*;


public class Test1Bis7 {

    private BerechnungLaufstrecke berechnung; // Interface

    @Before // setup machen, damit Tests unabhängig voneinander sein können
    public void setup() {
        berechnung = new BerechnungLaufstreckeImpl(); // Implementierung im Projekt
    }

    // (1)
    @Test
    public void testTeilnehmerVorhanden()  { // Test, ob prakt.lausfstrecke.code.Teilnehmer "Klaus" auch prakt.lausfstrecke.code.Teilnehmer des Wettbewerbs ist.

        Teilnehmer klaus = new Teilnehmer("Klaus", 20,25);
        berechnung.addTeilnehmer(klaus);
        assertTrue(berechnung.istTeilnehmer("Klaus"));

    }

    // (2)
    @Test
    public void teilnehmerIstNichtVorhanden() {

        assertFalse(berechnung.istTeilnehmer("Klaus"));

    }


    // (3)
    @Test (expected = TeilnehmerNotFoundException.class)
    public void teilnehmerNrNichtVorhanden() throws TeilnehmerNotFoundException {

        Teilnehmer klaus = new Teilnehmer("Klaus", 25,20);
        berechnung.addTeilnehmer(klaus);
        berechnung.findeTeilnehmer(23);

    }


    // (4)
    @Test
    public void teilnehmerNrIstVorhanden() throws TeilnehmerNotFoundException {
        Teilnehmer klaus = new Teilnehmer("Klaus", 23,25);
        berechnung.addTeilnehmer(klaus);
        berechnung.findeTeilnehmer(23);
        int expected = 23;
        int actual = berechnung.findeTeilnehmer(23).getTeilnehmerNr();
        assertEquals(expected, actual);

    }

    // (5)
    @Test (expected = TeilnehmerNotFoundException.class)
    public void testFindeTeilnehmer() throws TeilnehmerNotFoundException {

        berechnung.findeTeilnehmer(23);

    }


    // (6)
    @Test (expected = LaengeStreckeException.class)
    public void testAddiereLaufstreckeNegativ() throws LaengeStreckeException {

        berechnung.addiereLaufstrecke(46, -3.9);

    }

    // (7)
    @Test (expected = AlterTeilnehmerException.class)
    public void testAddiereLaufstreckeAlterNegativ() throws AlterTeilnehmerException {

        Teilnehmer michael = new Teilnehmer("Michael", 99, -1);
        berechnung.addTeilnehmer(michael);
        berechnung.addiereLaufstrecke(99, 12.57);

    }















}

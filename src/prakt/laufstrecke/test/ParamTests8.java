package prakt.laufstrecke.test;


import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import prakt.lausfstrecke.code.BerechnungLaufstrecke;
import prakt.lausfstrecke.code.Teilnehmer;
import prakt.lausfstrecke.code.BerechnungLaufstreckeImpl;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)

public class ParamTests8 {

    private BerechnungLaufstrecke berechnung;

    private int teilnehmerNr;
    private int alter;
    private double bisherigeStrecke;
    private double gelaufeneStrecke;
    private double expected;

    public ParamTests8(int teilnehmerNr, int alter, double bisherigeStrecke, double gelaufeneStrecke, double expected) {

        this.teilnehmerNr = teilnehmerNr;
        this.alter = alter;
        this.bisherigeStrecke = bisherigeStrecke;
        this.gelaufeneStrecke = gelaufeneStrecke;
        this.expected = expected;
    }

    @Before
    public void setup() {
        berechnung = new BerechnungLaufstreckeImpl();
        Teilnehmer teilnehmer = new Teilnehmer("prakt.lausfstrecke.code.Teilnehmer" + teilnehmerNr, teilnehmerNr, alter);
        teilnehmer.setGewichteteStrecke(bisherigeStrecke);
        berechnung.addTeilnehmer(teilnehmer);
    }

    @Parameterized.Parameters
    public static Collection<Object[]> param() {
        return Arrays.asList(new Object[][]{
                {34, 11, 13.2, 23.89, 41.868},
                {57, 14, 18.6, 45.64, 68.804},
                {96, 28, 33.9, 13.1, 47.0},
                {1, 56, 125.4, 39.31, 168.641},
                {49, 78, 56.7, 56.78, 124.836}
        });
    }


    @Test
    public void paramTests() throws Exception {
        berechnung.addiereLaufstrecke(teilnehmerNr, gelaufeneStrecke);
        double actual = berechnung.findeTeilnehmer(teilnehmerNr).getGewichteteStrecke();
        assertEquals(expected, actual, 0.001);
    }


}

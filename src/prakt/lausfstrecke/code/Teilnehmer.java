package prakt.lausfstrecke.code;

public class Teilnehmer {

    private String name;
    private int teilnehmerNr;
    private int alter;
    private double gewichteteStrecke;

    public Teilnehmer (String name, int teilnehmerNr, int alter) {
        this.name = name;
        this.teilnehmerNr = teilnehmerNr;
        this.alter = alter;
        this.gewichteteStrecke = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTeilnehmerNr() {
        return teilnehmerNr;
    }

    public void setTeilnehmerNr(int teilnehmerNr) {
        this.teilnehmerNr = teilnehmerNr;
    }

    public double getGewichteteStrecke() {
        return gewichteteStrecke;
    }

    public void setGewichteteStrecke(double gewichteteStrecke) {
        this.gewichteteStrecke = gewichteteStrecke;
    }

    public int getAlter() {
        return alter;
    }

    public void setAlter(int alter) {
        this.alter = alter;
    }


}

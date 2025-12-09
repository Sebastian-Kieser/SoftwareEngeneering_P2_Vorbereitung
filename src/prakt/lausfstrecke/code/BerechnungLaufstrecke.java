package prakt.lausfstrecke.code;

public interface BerechnungLaufstrecke {

    public boolean istTeilnehmer(String name);
    public Teilnehmer findeTeilnehmer(int teilnehmerNr);
    public void addTeilnehmer(Teilnehmer neuerTeilnehmer);
    public void delTeilnehmer(Teilnehmer entfernterTeilnehmer);
    public void addiereLaufstrecke(int teilnehmerNr, double strecke);

}

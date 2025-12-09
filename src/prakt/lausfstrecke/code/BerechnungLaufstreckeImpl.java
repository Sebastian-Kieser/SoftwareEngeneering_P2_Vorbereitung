package prakt.lausfstrecke.code;

import java.util.ArrayList;

public class BerechnungLaufstreckeImpl implements BerechnungLaufstrecke {

    private ArrayList<Teilnehmer> teilnehmerListe = new ArrayList<>();

    @Override
    public boolean istTeilnehmer(String name) {

        for (Teilnehmer teilnehmer : teilnehmerListe) {
            if (teilnehmer.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;

    }

    @Override
    public Teilnehmer findeTeilnehmer(int teilnehmerNr) throws TeilnehmerNotFoundException {

        for (Teilnehmer teilnehmer : teilnehmerListe) {
            if (teilnehmer.getTeilnehmerNr() == teilnehmerNr) {
                return teilnehmer;
            }
        }
        throw new TeilnehmerNotFoundException("Es gibt keinen prakt.lausfstrecke.code.Teilnehmer mit dieser TeilnehmerNr!");

    }

    @Override
    public void addTeilnehmer(Teilnehmer neuerTeilnehmer) {

        teilnehmerListe.add(neuerTeilnehmer);

    }

    @Override
    public void delTeilnehmer(Teilnehmer entfernterTeilnehmer) {

        teilnehmerListe.removeIf(teilnehmer -> teilnehmer == entfernterTeilnehmer);

    }

    @Override
    public void addiereLaufstrecke(int teilnehmerNr, double strecke) throws LaengeStreckeException, AlterTeilnehmerException, TeilnehmerNotFoundException {

        if (strecke < 0) {
            throw new LaengeStreckeException("Die Strecke darf nicht kleiner als 0, also nicht negativ sein!");
        }

        Teilnehmer teilnehmer = findeTeilnehmer(teilnehmerNr);

        if (teilnehmer.getAlter() < 0) {
            throw new AlterTeilnehmerException("Das Alter des Teilnehmers ist negativ und das darf nicht sein!");
        }

        int alter = teilnehmer.getAlter();
        double faktor;

        if (alter <= 12) {
            faktor = 1.2;
        } else if (alter <= 15) {
            faktor = 1.1;
        } else if (alter <= 49) {
            faktor = 1.0;
        } else if (alter <= 60) {
            faktor = 1.1;
        } else {
            faktor = 1.2;
        }

        double neueStrecke = teilnehmer.getGewichteteStrecke() + strecke * faktor;
        teilnehmer.setGewichteteStrecke(neueStrecke);

    }
}

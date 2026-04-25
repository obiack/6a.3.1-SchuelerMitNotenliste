import java.io.Serializable;
import java.util.*;

public class Schueler implements Comparable<Schueler>, Serializable {

    public static final long serialVersionUID = 1L;

    private int katalognummer;
    private String vorname;
    private String nachname;
    private char gruppe;

    Map<Gegenstand, Note> noten;


    public Schueler(int katalognummer, String vorname, String nachname, char gruppe) {
        this.katalognummer = katalognummer;
        this.vorname = vorname;
        this.nachname = nachname;
        this.gruppe = gruppe;
        noten = new EnumMap<>(Gegenstand.class);
    }
    public Schueler() {

    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Schueler schueler = (Schueler) o;
        return  katalognummer == schueler.katalognummer &&
                gruppe == schueler.gruppe &&
                Objects.equals(vorname, schueler.vorname) &&
                Objects.equals(nachname, schueler.nachname);
    }
    @Override
    public int hashCode() {
        return Objects.hash(katalognummer, vorname, nachname, gruppe);
    }
    @Override
    public int compareTo(Schueler schueler) {
        int cmp = Integer.compare(katalognummer, schueler.katalognummer);
        if (cmp!=0) return cmp;

        cmp = vorname.compareTo(schueler.vorname);
        if (cmp!=0) return cmp;

        cmp = nachname.compareTo(schueler.nachname);
        if (cmp!=0) return cmp;

        return Character.compare(gruppe,schueler.gruppe);
    }
    @Override
    public String toString() {
        return this.nachname;
    }
    public String notenListe() {
        String ret = "";

        for(Map.Entry<Gegenstand, Note> entry : noten.entrySet()) {

            if(!ret.isEmpty()) ret += ", ";
            ret += entry.getKey() + " (" + entry.getKey().getBeschreibung() + "): " + entry.getValue();

        }
        return ret;
    }
    public int note(Gegenstand g) {
        return noten.get(g).getValue();
    }
    public void noteHinzu(Gegenstand g, Note note) {
        noten.put(g, note);
    }
}
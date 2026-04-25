import java.util.*;

public class Main {

    public static void main(String[] args) {

        Schueler s1 = new Schueler(2,"Orlando","Liam",'B');
        Schueler s2 = new Schueler(6,"Peter","Paul",'B');

        Set<Schueler> schueler = new TreeSet<>();
        schueler.add(s1);
        schueler.add(s2);

        s1.noteHinzu(Gegenstand.SYT, Note.S1);
        s1.noteHinzu(Gegenstand.AM, Note.U2);
        s1.noteHinzu(Gegenstand.E1, Note.S1);
        s1.noteHinzu(Gegenstand.D, Note.S1);

        s2.noteHinzu(Gegenstand.SYT, Note.B3);
        s2.noteHinzu(Gegenstand.AM, Note.G4);
        s2.noteHinzu(Gegenstand.E1, Note.S1);
        s2.noteHinzu(Gegenstand.D, Note.N5);

        System.out.println(s1.notenListe());
        System.out.println(s2.notenListe());
        System.out.println(schueler);
    }

}

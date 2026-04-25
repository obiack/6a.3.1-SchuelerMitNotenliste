public class Main {

    public static void main(String[] args) {
        Schueler s = new Schueler(2,"Orlando","Liam",'B');
        s.noteHinzu(Gegenstand.SYT, 1);
        s.noteHinzu(Gegenstand.AM, 1);
        s.noteHinzu(Gegenstand.E1, 1);
        s.noteHinzu(Gegenstand.D, 1);

        System.out.println(s.notenListe());
    }
}

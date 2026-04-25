public enum Gegenstand {
    AM ("Angewandte Mathematik"),
    E1 ("Englisch"),
    D ("Deutsch"),
    SYT("Systemtechnik");


    private final String beschreibung;

    private Gegenstand(String beschreibung) {
        this.beschreibung = beschreibung;
    }
    public String getBeschreibung() {
        return beschreibung;
    }
}

public enum Note {
    S1("Sehr Gut",1),
    U2("Gut",2),
    B3("Befriedigen",3),
    G4("Genügend",4),
    N5("Nicht Genügend",5);

    private final String beschreibung;
    private final int value;

    private Note(String beschreibung, int value) {
        this.beschreibung=beschreibung;
        this.value=value;
    }
    public String getBeschreibung() {
        return this.beschreibung;
    }
    public int getValue() {
        return this.value;
    }
}

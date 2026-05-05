public class Fovaros {
    private String nev;
    private String rovidites;
    private int lakossag;
    private String fovaros;
    private int fovarosLakossag;

    public Fovaros(String line){
        String[] tomb = line.split(";");
        nev = tomb[0];
        rovidites = tomb[1];
        lakossag = Integer.parseInt(tomb[2]);
        fovaros = tomb[3];
        fovarosLakossag = Integer.parseInt(tomb[4]);
    }

    public String getNev() {
        return nev;
    }

    public String getRovidites() {
        return rovidites;
    }

    public int getLakossag() {
        return lakossag;
    }

    public String getFovaros() {
        return fovaros;
    }

    public int getFovarosLakossag() {
        return fovarosLakossag;
    }

    @Override
    public String toString() {
        return String.format("%s (%d millió)",nev, lakossag/1000000);
    }
}
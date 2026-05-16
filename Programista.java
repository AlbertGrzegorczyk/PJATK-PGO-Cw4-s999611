package cw4;

public class Programista extends Pracownik {
    private String glownyJezyk;
    private int liczbaRepozytoriow;

    public Programista(String idPracownika, String imie, String nazwisko, double stawkaBazowa, String glownyJezyk, int liczbaRepozytoriow) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.glownyJezyk = glownyJezyk;
        this.liczbaRepozytoriow = liczbaRepozytoriow;
    }
    @Override
    public String przedstawSie() {
        return super.przedstawSie() + " programuję w języku " + glownyJezyk;
    }

    @Override
    public double obliczKosztMiesieczny() {
        return super.getStawkaBazowa() + (liczbaRepozytoriow * 200);
    }
    public void wypiszTechnologie() {
        System.out.println("Główna technologia: " + glownyJezyk);
    }
}

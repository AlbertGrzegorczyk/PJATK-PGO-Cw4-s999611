package cw4;

public class Pracownik {
    private String idPracownika;
    private String imie;
    private String nazwisko;
    private double stawkaBazowa;

    public Pracownik(String idPracownika, String imie, String nazwisko, double stawkaBazowa) {
        this.idPracownika = idPracownika;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.stawkaBazowa = stawkaBazowa;
    }
    public final String pobierzIdPracownika() {
        return idPracownika;
    }
    public double getStawkaBazowa() {
        return stawkaBazowa;
    }

    public double obliczKosztMiesieczny() {
        return getStawkaBazowa();
    }

    public String przedstawSie() {
        return "Cześć, jestem " + imie + " " + nazwisko;
    }
    @Override
    public String toString() {
        return "Pracownik [ID: " + idPracownika + ", Imię: " + imie + ", Nazwisko: " + nazwisko + "]";
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pracownik inny = (Pracownik) obj;
        return this.idPracownika.equals(inny.pobierzIdPracownika());
    }


}

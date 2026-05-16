package cw4;

public class Tester extends Pracownik {

    private boolean czyAutomatyzujący;
    private int liczbaScenariuszy;

    public Tester(String idPracownika, String imie, String nazwisko, double stawkaBazowa,boolean czyAutomatyzujący, int liczbaScenariuszy) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.liczbaScenariuszy = liczbaScenariuszy;
        this.czyAutomatyzujący = czyAutomatyzujący;
    }

    @Override
    public String przedstawSie() {
        String koncowka;
        if (czyAutomatyzujący==true) {
            koncowka = " jestem testerem automatyzującym";
        } else {
            koncowka = " nie jestem testerem automatyzującym";
        }
        return super.przedstawSie() + koncowka;
    }

    @Override
    public double obliczKosztMiesieczny() {
        if(czyAutomatyzujący==true) {
            return super.getStawkaBazowa() + 1000;
        } return super.getStawkaBazowa();
    }
}

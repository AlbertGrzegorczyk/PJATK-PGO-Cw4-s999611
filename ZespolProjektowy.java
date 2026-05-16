package cw4;

import java.util.ArrayList;

public class ZespolProjektowy {
    private String nazwaProjektu;
    private ArrayList<Pracownik> pracownicy;

    public ZespolProjektowy(String nazwaProjektu) {
        this.nazwaProjektu = nazwaProjektu;
        this.pracownicy  = new  ArrayList<>();
    }

    public void dodajPracownika(Pracownik pracownik) {
        pracownicy.add(pracownik);
    }



    public double policzLacznyKoszt() {
        double suma = 0;
        for (Pracownik p : pracownicy) {
            suma += p.obliczKosztMiesieczny();
        }
        return suma;
    }

    public void wypiszSkladZespolu() {
        String pracownikZespolu;
        for (Pracownik p : pracownicy) {
            pracownikZespolu = p.toString();
            System.out.println(pracownikZespolu);
        }
    }
    public Pracownik znajdzPoId(String idPracownika) {
        for(Pracownik p : pracownicy) {
            if (p.pobierzIdPracownika().equals(idPracownika)){
                return p;
            }
        } return null;
    }

    public void wypiszProgramistow() {
        for (Pracownik p : pracownicy) {
            if (p instanceof Programista) {
                Programista programista = (Programista) p;
                programista.wypiszTechnologie();
            }
        }
    }



}

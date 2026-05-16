package cw4;

public class Main {
    public static void main(String[] args) {
        ZespolProjektowy zespol = new ZespolProjektowy("Alpha");

        Pracownik p1 = new Programista("P001", "Łukasz", "Kopciński", 6500, "Python", 3);
        Pracownik p2 = new Programista("P002", "Bartosz", "Rak", 10000, "Java", 2);
        Pracownik p3 = new Tester("T001", "Kuba", "Kluska", 8000, true, 1);
        Pracownik p4 = new Tester("T002", "Marta", "Barszcz", 7000, false, 2);

        zespol.dodajPracownika(p1);
        zespol.dodajPracownika(p2);
        zespol.dodajPracownika(p3);
        zespol.dodajPracownika(p4);

        System.out.println("skład zespołu: ");
        zespol.wypiszSkladZespolu();

        System.out.println("Łączny koszt zespołu: " + zespol.policzLacznyKoszt());

        System.out.println(p1.przedstawSie());
        System.out.println(p4.przedstawSie());

        zespol.wypiszProgramistow();

        Tester testowy = new Tester("T001", "xyz", "zyx", 5000, false, 0);
        System.out.println(p3.equals(testowy));

    }
}

package cat.projecte;

import java.util.List;
import java.util.Scanner;

public class View {
    private final Scanner sc = new Scanner(System.in);

    /**
     * @return
     */
    public String mainMenu() {
        System.out.println("\n1. Login\n2. Register\n0. Sortir");
        System.out.print("Opció: ");
        String option = sc.nextLine();
        sc.nextLine();
        return option;
        //throw new UnsupportedOperationException("Unimplemented method 'mainMenu'");
    }

/*
    public Esport EsportForm() {
        System.out.print("Nom de l'esport: ");
        return new Esport(sc.nextLine());
    }

    public String DemanarNomAtleta() {
        System.out.print("Nom de l'atleta: ");
        return sc.nextLine();
    }

    public int DemanarEsport(List<Esport> esports) {
        LlistaEsports(esports);
        System.out.print("ID de l'esport: ");
        int sportId = sc.nextInt();
        sc.nextLine();
        return sportId;
    }

    public int DemanarEsportPerFiltrar(List<Esport> esports) {
        LlistaEsports(esports);
        System.out.print("Introdueix l'ID de l'esport: ");
        int sportId = sc.nextInt();
        sc.nextLine();
        return sportId;
    }    

    public void LlistaAtletes(List<Atleta> list) {
        // Llistat d'usuaris
        System.out.println("MOSTRAR LLISTAT D'ATLETES....");
        for (Atleta atleta : list) {
            System.out.println(atleta.getCod()+ "\t" + atleta.getNombre() + "\t" + atleta.getEsport().getCod());
        }
    }

    public void LlistaEsports(List<Esport> list) {
        // Llistat d'usuaris
        System.out.println("MOSTRAR LLISTAT D'ESPORTS....");
        for (Esport esport : list) {
            System.out.println(esport.getCod()+ "\t" + esport.getName());
        }
    }
*/
    public void missatge(String message) {
        System.out.println(message);
    }

}

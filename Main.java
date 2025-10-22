import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;


import clases.Caso;
import clases.Detective;
import clases.Sospechoso;

public class Main {

    public static void main(String[] args) {

        boolean estado = true;
        Scanner scannerOpcion = new Scanner(System.in); 
        Scanner scannerDatoCaso = new Scanner(System.in); 

        ArrayList<Caso> casos = new ArrayList<>();
        ArrayList<Sospechoso> sospechoso = new ArrayList<>();

        Detective detective = new Detective("sjdhfgds", LocalDate.of(2000, 12, 12));
        Sospechoso sospechoso1 = new Sospechoso("kjhdf", "lskdf", LocalDate.of(2000, 3, 1), "kjsdhf", "kdsfj", "ksjdjhf");

        Caso caso1 = new Caso("456", detective, "skdfjh", sospechoso, "sdhfj");
        Caso caso2 = new Caso("446", detective, "skdfjh", sospechoso, "sdhfj");

        casos.add(caso1);
        casos.add(caso2);

        sospechoso.add(sospechoso1);

        System.out.println("--------------------------------------------------");
        System.out.println("-Bienvenido a la agencia de detectives El Destape-");
        System.out.println("--------------------------------------------------");
        while(estado) {
            System.out.println("Seleccione una opción:");
            System.out.println("1. Consultar casos");
            System.out.println("2. Salir");
            
            int opcion = scannerOpcion.nextInt();
            
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el num de kso");
                    String numCaso =  scannerDatoCaso.nextLine();

                    System.out.println("El numero de caso es: " + Caso.getNumeroCaso());
                    System.out.println("El nombre de caso es: " + Caso.getNombreClave());
                    break;
                case 2:
                    estado = false;
                    break;
                default: 
                    System.out.println("opcion invalida");
                    break;
            }
        }

        scannerOpcion.close();
        scannerDatoCaso.close();
        System.out.println("Fin del programa" );    
    }
}
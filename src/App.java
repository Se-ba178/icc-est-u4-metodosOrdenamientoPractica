import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        // Arreglo 
        int[] arregloOriginal = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        System.out.println("------- MENU -------");
        System.out.println("Ejecutar Ordenamientos pulse ( 1 )");
        System.out.println("Salir pulse ( 2 )");
        System.out.print("Ingrese opcion: ");
        
        int opcion = teclado.nextInt();

        if (opcion == 1) {
            
            System.out.println("\n-- Insertion Sort --");
            System.out.print("¿Insertion ascendente? (true/false): ");
            boolean insAsc = teclado.nextBoolean();

            System.out.println("\n-- Shell Sort --");
            System.out.print("¿Shell ascendente? (true/false): ");
            boolean shellAsc = teclado.nextBoolean();

            int[] copiaIns = new int[arregloOriginal.length];
            for (int i = 0; i < arregloOriginal.length; i++) {
                copiaIns[i] = arregloOriginal[i];
            }

            int[] copiaShell = new int[arregloOriginal.length];
            for (int i = 0; i < arregloOriginal.length; i++) {
                copiaShell[i] = arregloOriginal[i];
            }

            // Llamar a Insertion
            Insertion ins = new Insertion();
            ins.sort(copiaIns, insAsc);

            // Llamar a Shell
            Shell sh = new Shell();
            sh.sort(copiaShell, shellAsc);

        } else if (opcion == 2) {
            System.out.println("Saliendo del programa...");
        } else {
            System.out.println("Opción inválida.");
        }
        
        teclado.close();
    }
}
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        // Arreglo Principal de numeros 
        int[] arregloOriginal = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        System.out.println("------- MENU -------");
        System.out.println("Ejecutar Ordenamientos pulse ( 1 )");
        System.out.println("Salir pulse ( 2 )");
        //System.out.print("Ingrese opcion: ");
        
        int numero = teclado.nextInt();

        if (numero == 1) {
            
            System.out.println("\n-- Insertion Sort --");
            System.out.print("¿ascendente? (true/false): ");
            boolean insAsc = teclado.nextBoolean();

            System.out.println("\n-- Shell Sort --");
            System.out.print("¿ascendente? (true/false): ");
            boolean shellAsc = teclado.nextBoolean();

            //Copias de arreglos

            int[] copiaIns = new int[arregloOriginal.length];
            for (int i = 0; i < arregloOriginal.length; i++) {
                copiaIns[i] = arregloOriginal[i];
            }

            int[] copiaShell = new int[arregloOriginal.length];
            for (int i = 0; i < arregloOriginal.length; i++) {
                copiaShell[i] = arregloOriginal[i];
            }

            //  Insertion
            Insertion ins = new Insertion();
            ins.sort(copiaIns, insAsc);

            //  Shell
            Shell sh = new Shell();
            sh.sort(copiaShell, shellAsc);

        } else if (numero == 2) {
            System.out.println("Saliendo del programa");
        } else {
            System.out.println("No existe en el menu");
        }
        
        
    }
}
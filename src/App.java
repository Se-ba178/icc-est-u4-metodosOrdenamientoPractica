import java.util.Arrays;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int[] arreglo = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        System.out.println("------- MENU -------");
        System.out.println("Ejecutar Ordenamientos pulse ( 1 )");
        System.out.println("Salir pulse ( 2 )");

        int opcion = teclado.nextInt();

        if (opcion == 1) {
            

            System.out.println("Ejecutando ordenaminetos ");

            //  Preguntas booleanas
            System.out.println("Insertion ascendente? (true / false)");
            boolean insertionAscendente = teclado.nextBoolean();

            System.out.println("Shell ascendente? (true / false)");
            boolean shellAscendente = teclado.nextBoolean();


            // Imprimir Insertion
            int[] copiaInsertion = arreglo.clone();
            Insertion.sort(copiaInsertion, insertionAscendente);

            /**System.out.println(" ==== Metodo Insertion ====");
            
            System.out.println(" Arreglo original ");
            imprimir(arreglo);

            imprimir(copiaInsertion);*/
            





            // Imprimir Shell
            int[] copiaShell = arreglo.clone();
            Shell.sort(copiaShell, shellAscendente);

            System.out.println("==== Metodo Shell ====");
            System.out.println(" Arreglo original ");
            imprimir(arreglo);
            imprimir(copiaShell);









        } else if (opcion == 2) {

            System.out.println("Saliendo del programa");
            return;

        } else {

            System.out.println("Opción inválida");
        }

        
    }

    /**public static void imprimir(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + "   ");
        }
        System.out.println();
    }*/
    
}

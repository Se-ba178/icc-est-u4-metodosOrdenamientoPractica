public class Insertion {

    public void imprimir(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + "\t");
        }
    }

    public void sort(int[] array, boolean asc) {
        
        if (asc) {
            System.out.println("===== METODO INSERTION ASCENDENTE =====");
        } else {
            System.out.println("===== METODO INSERTION DESCENDENTE =====");
        }

        System.out.println("\nArreglo original:");
        imprimir(array);
        System.out.println("\n");

        int n = array.length;
        int comparaciones = 0;
        int iteraciones = 0;
        int cambios = 0;

        for (int i = 1; i < n; i++) {
            iteraciones++;
            int metodo = array[i]; 
            int j = i - 1;        

            System.out.print("I" + iteraciones + "\t");
            imprimir(array);
            System.out.println(); 

            while (j >= 0) {
                comparaciones++;
                
                boolean condicion = false ;
                if (asc ) {
                    if (array[j] > metodo) { condicion = true; }
                } else {
                    if (array[j] < metodo) { condicion = true; }
                }


                System.out.print("\t"); 
                
                for (int y = 0; y < j; y++) {
                    System.out.print("\t");
                }
                
                System.out.print(metodo + "\t" + array[j]);
                
                for (int y = j + 2; y < n; ++y) {
                    System.out.print("\t");
                }

                String mensaje = "no";
                if (condicion) { mensaje = "si"; }
                
                System.out.print("\t\ta=" + j + " b=" + (j + 1) + " [a]=" + array[j] + " [b]=" + metodo + " cambio =" + mensaje);
                System.out.println(); 

                if (condicion) {
                    array[j + 1] = array[j];
                    cambios++;
                    j--;
                } else {
                    break;
                }
            }
            array[j + 1] = metodo;
            System.out.println(); 
        }

        System.out.println("Arreglo final ");
        imprimir(array);
        System.out.println("\nCOMPARACIONES: " + comparaciones );
        System.out.println("ITERACIONES: " + iteraciones );
        System.out.println("CAMBIOS: " + cambios);
        System.out.println();

    }
}
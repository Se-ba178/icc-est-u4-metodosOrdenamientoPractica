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
            int llave = array[i]; 
            int j = i - 1;        

            System.out.print("I" + iteraciones + "\t");
            imprimir(array);
            System.out.println(); 

            while (j >= 0) {
                comparaciones++;
                
                boolean condicion = false;
                if (asc == true) {
                    if (array[j] > llave) { condicion = true; }
                } else {
                    if (array[j] < llave) { condicion = true; }
                }


                System.out.print("\t"); 
                
                for (int k = 0; k < j; k++) {
                    System.out.print("\t");
                }
                
                System.out.print(llave + "\t" + array[j]);
                
                for (int k = j + 2; k < n; k++) {
                    System.out.print("\t");
                }

                String mensajeCambio = "no";
                if (condicion == true) { mensajeCambio = "si"; }
                
                System.out.print("\t\ta=" + j + " b=" + (j + 1) + " [a]=" + array[j] + " [b]=" + llave + " cambio=" + mensajeCambio);
                System.out.println(); 

                if (condicion == true) {
                    array[j + 1] = array[j];
                    cambios++;
                    j--;
                } else {
                    break;
                }
            }
            array[j + 1] = llave;
            System.out.println(); 
        }

        System.out.println("---------------------------------------------------------");
        System.out.print("RESULTADO FINAL: ");
        imprimir(array);
        System.out.println("\nCOMPARACIONES: " + comparaciones );
        System.out.println("ITERACIONES: " + iteraciones );
        System.out.println("CAMBIOS: " + cambios);
    }
}
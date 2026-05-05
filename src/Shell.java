public class Shell {

    public void imprimir(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + "\t");
        }
    }

    public void sort(int[] array, boolean asc) {
        if (asc) {
            System.out.println("===== METODO SHELL ASCENDENTE =====");
        } else {
            System.out.println("===== METODO SHELL DESCENDENTE =====");
        }

        System.out.println("\nArreglo original:");
        imprimir(array);
        System.out.println("\n");

        int n = array.length;
        int comparaciones = 0;
        int iteraciones = 0;
        int cambios = 0;

        for (int gap = n / 2; gap > 0; gap /= 2) {
            
            for (int i = gap; i < n; i++) {
                iteraciones++;
                int metodoShe = array[i];
                int j = i;
                boolean primerComparacion = true;

                System.out.println(); 

                while (j >= gap) {
                    comparaciones++;
                    
                    boolean condicion = false;
                    if (asc) {
                        if (array[j - gap] > metodoShe) condicion = true;
                    } else {
                        if (array[j - gap] < metodoShe) condicion = true;
                    }

                    if (primerComparacion) {
                        System.out.print("I" + iteraciones + "\t");
                        imprimir(array);
                        //Espacios
                        System.out.print(" ");
                        
                        String mensaje = "no";
                        if (condicion) mensaje = "si";

                        System.out.println("gap=" + gap + " a=" + (j - gap) + " b=" + j + 
                                           " [a]=" + array[j - gap] + " [b]=" + metodoShe + " cambio=" + mensaje);
                        
                        primerComparacion = false;
                    } else {
                        
                        System.out.print("\t"); 
                        
                        for (int k = 0; k < n; ++k) {
                            if (k == j - gap) {
                                System.out.print( metodoShe + "\t"); 
                            } else if (k == j) {
                                System.out.print(array[j - gap] + "\t"); 
                            } else {
                                System.out.print("\t"); 
                            }
                        }
                        
                        System.out.print(" ");
                        
                        String mensaje = "no";
                        if (condicion) mensaje = "si";

                        System.out.println("gap=" + gap + " a=" + (j - gap) + " b=" + j + 
                                           " [a]=" + array[j - gap] + " [b]=" + metodoShe + " cambio=" + mensaje);
                    }

                    if (condicion) {
                        array[j] = array[j - gap];
                        cambios++;
                        j -= gap;
                    } else {
                        break;
                    }
                }
                array[j] = metodoShe;
            }
        }

        System.out.println("Arreglo final ");
        imprimir(array);
        System.out.println("\nCOMPARACIONES: " + comparaciones);
        System.out.println("ITERACIONES: " + iteraciones);
        System.out.println("CAMBIOS: " + cambios);
        
    }
}
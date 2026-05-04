public class Insertion {

    
    public void imprimir(int[] array) {

        for (int i = 0; i < array.length; i++) {   // este en duda
            System.out.print(array[i] + "   ");
        }
        System.out.println();
    }
        
    public  void sort(int[] array, boolean asc){

        System.out.println(" ==== Metodo Insertion ====");
        System.out.println();    
        System.out.println(" Arreglo original ");
        imprimir(array);
        System.out.println("\n");
        int x = array.length;
        int comparaciones = 0;
        int iteraciones = 0;
        int cambios = 0;

        for(int i = 1; i < array.length; ++i){
            int  metodo = array[i];
            iteraciones ++;
            int j = i - 1;

            System.out.println("I1" + i + "\t" );// \t
            imprimir(array);

            
            while(j >= 0  ){
                comparaciones ++;
                boolean y = asc ? (array[j] > metodo ):( array[j] < metodo);

                if(y){
                    int c = j ;
                    int e = j + 1 ;
                    System.out.println("a=" + c + "b=" + e + "[a]=" + array[j] + "[b]=" + metodo + "Cambios = Si"  );//Sino cambiar a un system

                    for(int u = 0 ;u < array.length;u++){
                        if(u == c ){
                            System.out.println(array[e]);


                    }

                }
                }

                
                
            }
            
            array[j + 1] = metodo;
        }  


    }



}

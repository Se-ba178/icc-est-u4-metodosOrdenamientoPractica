public class Shell {
    public static void sort(int[] array, boolean ascendente){

        int x = array.length;

        // Primer Gap
        for(int gap = x / 2 ;  gap > 0; gap /=2){

            for(int i = gap; i < x ; i++){
                int valor = array[i];
                int j =i;

                if(ascendente){
                    for(j = i; j >= gap  && array[j - gap] > valor;j -=gap){
                        array[j] = array[j - gap];
                    }
                }else{ for(j = i; j >= gap  && array[j - gap] < valor;j -= gap){
                        array[j] = array[j - gap];
                }

                }

                array[j] = valor;

            }

        }

    }
    
}

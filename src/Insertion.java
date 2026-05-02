public class Insertion {
    public static void sort(int[] array, boolean ascendente){
        for(int i = 1; i < array.length; i++){
            int  metodo =array[i];
            int j = i - 1;

            if(ascendente){
                while(j >= 0 && array[j] > metodo){
                    array[j + 1] = array[j];
                    j--;
                }
            }else{
                while(j  >= 0 && array[j] < metodo){
                    array[j + 1] = array[j];
                    j--;
                }
                
            }
            array[j + 1] = metodo;

        }

    }
}

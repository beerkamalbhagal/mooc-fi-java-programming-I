import java.util.Arrays;
 
public class MainProgram {

    public static void main(String[] args) {
        // write your test code here
int[] numbers = {8, 3, 7, 9, 1, 2, 4};
MainProgram.sort(numbers);
    }

    public static int smallest(int[] array){
        if(array.length == 0){
            return 0;
        }
        int smallest = array[0];
        for (int s : array){
            if (s < smallest){
                smallest = s;
            }
        }
        return smallest;
    }

    public static int indexOfSmallest(int[] array){
        int small = smallest(array);
        for(int i = 0; i < array.length; i++){
            if (array[i] == small){
                return i;
            }
        }
        return -1;
    }

    public static int indexOfSmallestFrom(int[] table, int startIndex){
        int min = table[startIndex];
        int initial = startIndex;
        for (int i = initial; i < table.length; i++){
            if (table [i] < min){
                min = table[i];
                initial = i;
            }
        }
        return initial;
    }

    public static void swap(int[] array, int index1, int index2){
        int swapper = array[index1];
        array[index1] = array[index2];
        array[index2] = swapper;
    }

    public static void sort(int[] array){
        System.out.println(Arrays.toString(array));
        for(int i = 0; i < array.length - 1; i++){
            swap(array, i, indexOfSmallestFrom(array, i));
            System.out.println(Arrays.toString(array));
        }
    }


}

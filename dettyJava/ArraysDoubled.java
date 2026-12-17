import java.util.Arrays;


public class ArraysDoubled{
    public static void main(String[] args){
        
        int [] array = {2, 4, 6, 8, 10};
        System.out.println(Arrays.toString(doubleArray(array)));
    }

    public static int[] doubleArray(int [] array){
        int [] newArray = new int[array.length *3];
        for(int index = 0; index < array.length; index++){
            newArray[index] = array[index];
            newArray[index + array.length] = array[index]*2;
            newArray[index + 2 * array.length] = array[index]*10;
        }
        return newArray;
    }
}
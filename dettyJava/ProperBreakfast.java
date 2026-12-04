import java.util.Arrays;



public class ProperBreakfast{

    public static void main(String[] args){

        int[] numbers = {2, 5, 8, 9, 4, 11, 14};
        System.out.println(Arrays.toString(properBreakfast(numbers)));
    }

    public static boolean[] properBreakfast(int[] numbers){

        boolean[] result = new boolean[numbers.length];

        for (int index =0; index < numbers.length; index++){

            if (numbers[index] % 2 ==0){
                result[index] = true;
                
            } 
            
            else{
                result[index] = false;
            }
        }

        return result;
    }
}
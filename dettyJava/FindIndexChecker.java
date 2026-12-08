import java.util.Arrays;

	public class FindIndexChecker{
		public static void main(String[] args){
			
        int[] numbers = {1, 10, 13, 3, 6};
        System.out.println(indexCheck(numbers, 6));
        System.out.println(indexCheck(numbers, 5));
        
    }


    	public static int indexCheck(int[] number, int check){
        
        
        for (int index = 0; index < number.length; index++){
            if (number[index] == check){
                return index;
                
            }
        }
        
        return -1;
    }

}

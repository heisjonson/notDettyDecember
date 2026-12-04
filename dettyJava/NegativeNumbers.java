import java.util.Arrays;



	public class NegativeNumbers{
		public static void main(String[] args){
			
			int [] numbers = {23, -5, 4, -8, -9, 17, -15, 1, 6, -2, -6, -76, 50, -20};
			System.out.println (negativeNumber(numbers));
		
	}
		
			public static int negativeNumber (int[] numbers){
			int counter = 0;
			
			for (int index = 0; index < numbers.length; index++){
				
			if (numbers[index] < 0){
				
				counter++;
			}
					
			} 
			
			return counter;
				
		}
			
		}

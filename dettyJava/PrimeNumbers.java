
import java.util.Scanner;

	public class PrimeNumbers{
		public static void main(String... args){
			
		Scanner input = new Scanner(System.in);
			
			
			int counter =0;
	
			System.out.print("Enter a prime number: ");
				int numbers = input.nextInt();
		 
			
		for(int count =1; count <= numbers; count++){
				
			if(numbers % count == 0){
			counter++;
			} 
		}
			
		if(counter == 2 && numbers > 1){
				
			System.out.println("This is a Prime Number");	
				
			}
		else{
				
				System.out.println("This is not a Prime Number");	
				
			} 
			
		for (int current =2; current <= numbers; current++){
			int counterTwo =0;
			
		for(int numberTwo =1; numberTwo <=current; numberTwo++){
			
			if(current % numberTwo ==0){
				counterTwo++;
			}
				
			
			}
			if (counterTwo == 2){
				System.out.print(current + " ");
			} 
		}	
			 
		} 
			
					
		}
			
		

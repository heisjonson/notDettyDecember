import java.util.Scanner;

	public class GuessingNumberGame{
		public static void main(String... args){
			
		Scanner input = new Scanner(System.in);
			
	
		int guess =46;
		 
			
		while (true){
			
			
			System.out.print("Enter A random number: ");
				int numbers = input.nextInt();
				
			if(numbers > guess){
				
				System.out.println("Guess is too high: ");	
				
			} 
			if(numbers < guess){
				
				System.out.println("Guess is too low: ");	
				
			}
			if(numbers == guess){
				
				System.out.println("Congratulation!!! You've won!!");	
				break;
			} 
				
			} 
		} 
			
					
		}
			
		

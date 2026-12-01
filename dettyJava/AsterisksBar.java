import java.util.Arrays;
import java.util.Scanner;

	public class AsterisksBar{
		public static void main(String[] args){
			
			Scanner input = new Scanner(System.in);
			
			//int count = 0;
			int number =0;
			int [] numbers = new int [13];
			
			while(number != 22){
				
				System.out.print("Enter Number from 1 to 15(22 to stop): ");
					 number = input.nextInt();
				if (number >1 && number < 15){
					numbers[number - 2]=number;
				}
				else{
					System.out.println("Invalid Number try again");
				}
			
			//count++;
		
			}
				
			for(int digit =0; digit < numbers.length; digit++){
				if (numbers[digit] > 0){
				System.out.print((digit+2) + ": ");
				for(int asterisk = 0; asterisk < numbers[digit]; asterisk++){
					System.out.print(" *");
			}
			System.out.println();	
			}
						
			}			
			
		}
	}
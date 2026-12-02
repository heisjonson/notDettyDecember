import java.util.Scanner;

	public class LoveBirdsChecker{
		
		public static void main(String... args){
			
		System.out.print(loversChecker());
		
		}
		
		public static String loversChecker(){
			Scanner input = new Scanner(System.in);
			
			System.out.print("Male Numbers of petals ");
			int maleFlowers = input.nextInt();
			
			System.out.print("Female Numbers of petals ");
			int femaleFlowers = input.nextInt();
			
			
			
		if (maleFlowers %2==0 && femaleFlowers % 2==0 || femaleFlowers % 2 !=0 && maleFlowers %2 !=0){
			
			return "You are not in love";
		}	
		else {
			return "You are LoveBirds";
		}
		
		}
			
		
	}
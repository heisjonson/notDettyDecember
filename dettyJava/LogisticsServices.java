import java.util.Scanner;

	public class LogisticsServices {
		public static void main(String...args) {
			
			Scanner input = new Scanner(System.in);
	
	
	System.out.print("How many packages did you deliver: ");
		int numbers = input.nextInt();
		
	String result = ridersLogisticsCalculator(numbers);
		System.out.println(result);
}





	public static String ridersLogisticsCalculator ( int numbers) {
		int basePay =5000;
		int totalPay = 0;
	if (numbers < 0 || numbers > 100) {
 	 System.out.println("Invalid input");
}
	else if (numbers >= 70) {
    	 totalPay = (numbers * 500) + basePay;
    }
    
	else if (numbers >= 60 && numbers <= 69 ) {
    	 totalPay = (numbers * 250) + basePay;
    }
    
	else if (numbers >= 50 && numbers <= 59 ) {
     	totalPay = (numbers * 200) + basePay;
    }
    
	else if ( numbers < 50 ) {
     	totalPay = (numbers * 160) + basePay;
    }
    
	return ("Your total deliveries is " + numbers + " packages is total Pay is " + totalPay);


	}
}


import java.util.Scanner;

    public class CreditCardValidator{
        public static void main(String[] args){
            Scanner input = new Scanner(System.in);
            
            System.out.print("Hello! Kindly Enter your Card details to verify: ");
            long cardNumber = input.nextLong();
            
            int position = 0;
            int sumEven = 0;
            int sumOdd =0;
            
            
            for(; cardNumber > 0; cardNumber/=10){
            	position++;
            	if(position % 2 ==0){
            		long digit = cardNumber % 10 *2;
            		if(digit > 9){
            			long newDigit = digit % 10 + digit /10;
            			digit = newDigit;
            			sumEven += digit;
            		}
            		else{
            			sumEven+= digit;
            		} 
            		
            	}
            	else{
            		long digit = cardNumber %10;

            		if(digit > 9){
            			long newDigit = digit % 10 + digit /10;
            			digit = newDigit;
            			sumOdd += digit;
            		}
            		else{
            			sumOdd+= digit;
            		}
                    
            } 
            
    
        }
        long total = sumOdd + sumEven;
            System.out.println(total);
                if(total % 10 == 0){

                    System.out.println("Valid Card Number");
                    }
                    
                else{
                    System.out.println("Invalid Card Number");

            	}
            for(; cardNumber > 100; cardNumber /= 10){

                long number = cardNumber % 10;
                if(number == 37){
                    System.out.println("American Express Card");
                }
                else if(number == 4){
                    System.out.println("Visa Card");
                }
                else if(number == 5){
                    System.out.println("Master Card");
                }
                else if(number == 6){
                    System.out.println("Discover Card");
                }



        }

    }
}
                

    
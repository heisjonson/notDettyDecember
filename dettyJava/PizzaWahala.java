import java.util.Scanner;

	public class PizzaWahala{
		public static void main(String[] args){
			Scanner input = new Scanner(System.in);
			
		System.out.print("Enter Number of Guest: ");
		int numbers = input.nextInt();
		
		
			int pizzaSize = 0;
			int pricePerBox =0;
			int numberOfBoxes = 0;
			int remainingSlice = 0;
			int price = 0;
			
		System.out.print("""
		
				Enter Type of Pizza
				1. Sapa Size
				2. Small Money
				3. Big Boys
				4.Odogwu
		
		
			""");
			int choice = input.nextInt();
			
		if (choice == 1){
			pizzaSize = 4;
			pricePerBox = 2500;
			}
		else if(choice == 2){
			pizzaSize = 6;
			pricePerBox = 2900;
		}
		else if (choice == 3){
			pizzaSize = 8;
			pricePerBox = 4000;

		}
		else if (choice == 4){
			pizzaSize = 12;
			pricePerBox = 5200;
		}
		else {
			System.out.println("Invalid input");
		}
		
		if (pizzaSize != 0){
			if(numbers%pizzaSize ==0){
				numberOfBoxes = numbers / pizzaSize;
			}
			else {
				numberOfBoxes = (numbers / pizzaSize) +1;
			}
			remainingSlice = (numberOfBoxes * pizzaSize) - numbers;
			
			price = numberOfBoxes * pricePerBox;
			
			System.out.printf("\nThe Amount of Boxes of Pizza to be bought is %d\n", numberOfBoxes);

            System.out.printf("The Remaining Slices would be %d\n", remainingSlice);

            System.out.printf("The Total Price is %d\n", price); 
		}
		
		}
	}
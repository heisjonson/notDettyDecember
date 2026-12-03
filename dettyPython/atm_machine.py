
balance = 1000;
		
	
while True:
	atmMachine = (""" 
			
						Welcome to Semicolon Bank
						
					Press
				
					1. Check balance
					2. Withdraw
					3. Deposit
					0. Exit
					
								""")
			
	print(atmMachine)
	userInput = int(input("Enter a number: "))
					
	match userInput:
		case 1: 
			print("You have a balance of #1000")
			
				
		case 2: 
			withdrawAmount = int(input("How much do you want to withdraw: "))
					
			if balance >= withdrawAmount:
				balance = balance - withdrawAmount;
				print(f"Withdrawal Successful....You have #{balance} remaining")
							
					
			else:
				print("Insufficient Balance...Try again")
				
	
		case 3: 
			depositAmount = int(input("How much do you want to deposit: "))
					
			balance = balance + depositAmount;
			print(f"Deposit successful, New balance is #{balance}")
			
				
		case 0: 
			print("Thank you for banking with us!");
			break
				
		case _: 
			print("Invalid input....Try Again");
				
				
			
		
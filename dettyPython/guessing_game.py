

guess = 46
		 
			
while True:
		
	numbers = int(input("Enter A random number: "));
		
	if numbers > guess:
		print("Guess is too high")	
				 
	if numbers < guess:
		print("Guess is too low")	
	if numbers == guess:
		print("Congratulation!!! You've won!!")	
		break;
	
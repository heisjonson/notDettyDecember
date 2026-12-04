


def negative_numbers(numbers):
	
	counter = 0;
			
			
	for index in range(len(numbers)):				
			
			if numbers[index] < 0:
				
				counter+=1
			 
			
			return counter;
				

numbers = [23, -5, 4, -8, -9, 17, -15, 1, 6, -2, -6, -76, 50, -20]
		
print(negativeNumbers(numbers))
		
	

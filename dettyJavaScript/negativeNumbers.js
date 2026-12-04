


function negativeNumbers(numbers){
	
		let counter = 0;
			
			
			for (let index = 0; index < numbers.length; index++){
				
				if (numbers[index] < 0){
				
				counter++;
			}
					
		} 
			
			return counter;
				
		}
		
		let numbers = [23, -5, 4, -8, -9, 17, -15, 1, 6, -2, -6, -76, 50, -20];
		
		console.log(negativeNumbers(numbers));
		
	

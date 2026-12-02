const prompt = require('prompt-sync')();
	
	
	
	
	let guess =46;
		 
			
		while (true){
			
			
			let numbers = Number(prompt("Enter A random number: "));
			
				
			if(numbers > guess){
				console.log("Guess is too high: ")	
				
			} 
			if(numbers < guess){
				console.log("Guess is too low: ")	
				
			}
			if(numbers === guess){
				console.log("Congratulation!!! You've won!!")	
				break;
			}
		}
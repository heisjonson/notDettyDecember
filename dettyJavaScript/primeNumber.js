const prompt = require('prompt-sync')();



	
			let counter =0;
	
			let numbers = Number(prompt("Enter a prime number: "));
				
		 
			
		for(let count =1; count <= numbers; count++){
				
			if(numbers % count == 0){
			counter++;
			} 
		}
			
		if(counter == 2 && numbers > 1){
				
			console.log("This is a Prime Number");	
				
			}
		else{
				
				console.log("This is not a Prime Number");	
				
			} 
			
		for (let current =2; current <= numbers; current++){
			let counterTwo =0;
			
		for(let numberTwo =1; numberTwo <=current; numberTwo++){
			
			if(current % numberTwo ==0){
				counterTwo++;
			}
				
			
			}
			if (counterTwo == 2){
				console.log(current + " ");
			} 
		}	
			 
	

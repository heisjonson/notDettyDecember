
const prompt = require('prompt-sync')();




	function loveBirdsChecker(maleFlowers, femaleFlowers){
		
		if (maleFlowers %2==0 && femaleFlowers % 2==0 || femaleFlowers % 2 !=0 && maleFlowers %2 !=0){
			
			return "You are not in love";
		}	
		else {
			return "You are LoveBirds";
		}
	}
			
			
			let maleFlowers = Number(prompt("Male Numbers of petals "));

			let femaleFlowers = Number(prompt("Female Numbers of petals "));
		
			
		console.log(loveBirdsChecker(maleFlowers, femaleFlowers));	
			
			
				
		
			
		
	
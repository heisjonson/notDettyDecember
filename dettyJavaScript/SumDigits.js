const prompt = require(`prompt-sync`)();

let number = Number(prompt("Enter Multiply Numbers: "));


let sum = 0;
let count = 0
let extract =0

if (number > 9){
	
	while (count > 0){
	
		extract = Math.floor(number % 10);
		extract = Math.floor(number / 10);
		
		count+= extract
				
	}
	console.log(count);
	
	}
	else{
		console.log("Invalid Number")
}
const prompt = require('prompt-sync')();

	
		
			
		let numbers = prompt("Enter Number of Guest: ");
		
		
		
			let pizzaSize = 0;
			let pricePerBox =0;
			let numberOfBoxes = 0;
			let remainingSlice = 0;
			let price = 0;
			
		console.log(`
		
				Enter Type of Pizza
				
				1. Sapa Size
				2. Small Money
				3. Big Boys
				4. Odogwu
				
				`);
			let choice = Number(prompt(`Enter Your Choice: `));
			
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
			console.log("Invalid input");
		}
		
		if (pizzaSize != 0){
			if(numbers%pizzaSize ==0){
				numberOfBoxes = numbers / pizzaSize;
			}
			else {
				numberOfBoxes = Math.floor(numbers / pizzaSize) +1;
			}
			remainingSlice = (numberOfBoxes * pizzaSize) - numbers;
			
			price = numberOfBoxes * pricePerBox;
			
			console.log(`The Amount of Boxes of Pizza to be bought is ${numberOfBoxes}`);

            console.log(`The Remaining Slices would be ${remainingSlice}`);

            console.log(`The Total Price is ${price}`); 
		}
		
	
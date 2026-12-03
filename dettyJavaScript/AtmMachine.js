const prompt = require('prompt-sync')();

	let balance = 1000;
		
	
		while(true){
			let atmMachine = (` 
			
						Welcome to Semicolon Bank
						
					Press
				
					1. Check balance
					2. Withdraw
					3. Deposit
					0. Exit
					
								`);
			
			console.log(atmMachine);
			let userInput = Number(prompt("Enter a number: "));
				
				
			switch(userInput){
				case 1: {
					console.log("You have a balance of #1000");
					break;

				}
				case 2: {
					let withdrawAmount = Number(prompt("How much do you want to withdraw: "));
					
					if(balance >= withdrawAmount){
						balance = balance - withdrawAmount;
						console.log(`Withdrawal Successful....You have ${balance} remaining`);
						break;
						
					}
					else{
						console.log("Insufficient Balance...Try again");
						break;

					}
				}
				case 3: {
					let depositAmount = Number(prompt("How much do you want to deposit: "));
					
						balance = balance + depositAmount;
					console.log(`Deposit successful, New balance is, ${balance}`);
					break;
				}
				case 0: {
					console.log("Thank you for banking with us!");
					return;
				}
				default: {
				console.log("Invalid input....Try Again");
				
				}
			}
		}
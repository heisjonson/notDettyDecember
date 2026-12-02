const prompt = require('prompt-sync')();

	let numbers = prompt("How many packages did you deliver: ");
		let result = ridersLogisticsCalculator(numbers);
		console.log(result);



function ridersLogisticsCalculator(numbers) {
	let basePay = 5000;
	let totalPay = 0;

if (numbers < 0 || numbers > 100) {
  console.log("Invalid Input");
}
else if (numbers >= 70) {
     totalPay = (numbers * 500) + basePay;
    }
else if (numbers >= 60 && numbers <= 69 ) {
     totalPay = (numbers * 250) + basePay;
    }
else if (numbers >= 50 && numbers <= 59 ) {
     totalPay = (numbers * 200) + basePay;
    }
else if ( numbers < 50 ) {
     totalPay = (numbers * 160) + basePay;
    }
return (`Your total deliveries is  ${numbers}  packages total Pay is  ${totalPay}`);
}

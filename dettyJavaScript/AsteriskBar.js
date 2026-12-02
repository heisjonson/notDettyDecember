const prompt = require('prompt-sync')();


let numbers = []
let number =0;

while (number != 22){

    number = Number(prompt("Enter Number from 1 to 15 (22 to stop): "));

    if (number > 1 && number < 15){
        numbers.push(number);
    }
    else if (number != 22){
        console.log("Invalid Number try again");
    }
}

for (let digit = 0; digit < numbers.length; digit++){
	

    let result = numbers[digit] + ": ";

    for (let asterisk = 0; asterisk < numbers[digit]; asterisk++){
        result = result + " *";
    }

    console.log(result);
}


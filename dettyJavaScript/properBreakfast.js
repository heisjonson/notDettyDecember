

function properBreakfast(numbers){

    for (let index =0; index < numbers.length; index++){

        if (numbers[index] % 2 ===0){
            numbers[index] = true;
            
        } 
        
        else{
            numbers[index] = false;
            
        }
    }

    return numbers;
}

let numbers = [2, 5, 8, 9, 4, 11, 14];

console.log(properBreakfast(numbers));


function indexCheck(number, check){
        
        for (let index = 0; index < number.length; index++){
            if (number[index] === check){
                return index;
                
            }
        }
        
        return -1;
    }
    function findIndexChecker(){
        const numbers = [1, 10, 13, 3, 6];
        console.log(indexCheck(numbers, 6));
        console.log(indexCheck(numbers, 5));
        
}
findIndexChecker();

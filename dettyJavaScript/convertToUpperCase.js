function convertToUpperCase(word) {
    
    let result = " ";

    for (let index = 0; index < word.length; index++) {
    	
        let text = word.charCodeAt(index);

        
        if (text >= 97 && text <= 122) {
        	
            result += String.fromCharCode(text - 32);
            
        } 
        
        else {
            result += word[index];
        
        }
    }

    return result;
}

console.log(convertToUpperCase("the lord is good"));

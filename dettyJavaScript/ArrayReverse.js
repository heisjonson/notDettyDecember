

function ArrayReverse(words){
					
 
 		let reverse = new Array(words.length);
 
 
 		for(let index=words.length-1; index>=0; index--){
 
 			reverse[words.length-1-index]= words[index];
  	
 		
 		}
 
 
		return reverse;
 
 }
 

let text  = ["Semicolon", "After", "Johnson", "life"];
console.log(ArrayReverse(text))

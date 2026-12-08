

function EvenIndex(){
				
			let word = "Johnson";
			let count =0;
				
		
		for(let index =0; index < word.length; index++){
					
				if(word.charCodeAt(index) % 2 ==0){
						
						count+=1;
					}
		
				}
			console.log(count);
			
			let result = new Array(Math.floor(count+1/2));
			
			let position =0;
			  
			  for(let newIndex =0; newIndex < word.length; newIndex+=2){
			  	
			  	result[position++] = (word.charAt(newIndex));
			  }
			  console.log(result);
			
			}
				
			
		EvenIndex()
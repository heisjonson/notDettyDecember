



	function countingLetter(text){
			

			let count = [];
			
			let words = text.split(" ");
			
			for (let index = 0; index < words.length; index++){
				
				if (words[index].length > 5){
					
					count.push(words[index]);
				}
					
			} 
				return count;
		
	}
	
	console.log(countingLetter("Semicolon After Johnson life"));
	
		
				
	
			
		






	function SplitWords(text){
		
		
			let spaces = 0;
			
			for (let index = 0; index < text.length; index++){
				
				if (text[index] === ' '){
					
					spaces++;
				}
					
			} 
			
			let words = new Array(spaces + 1);
			
			let word = "";
			let position = 0;
			
			
			for (let index = 0; index < text.length; index++){
				
				let letter = text[index];
				
				if (letter === ' '){
					
					words[position] = word;
					position++;
					word = "";
				}
				else{
					word = word + letter;
				}
			}
			words[position] = word;
			
			return words;
				
		}
			
		console.log(SplitWords("Semicolon After Johnson life"));


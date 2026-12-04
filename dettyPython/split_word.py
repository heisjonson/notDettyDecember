



def split_word(text):
		
	spaces = 0;
			
	for index in range(len(text)):
			
		if text[index] == ' ':
					
			spaces+=1
				
					
	words = [None] * (spaces + 1)
			
	word = ""
	position = 0
			
			
	for index in range(len(text)):
				
		letter = text[index]
				
		if letter == ' ':
					
			words[position] = word
			position+=1
			word = ""
			
		else:
			word = word + letter
			
			
	words[position] = word
			
	return words
				

print(split_word("Semicolon After Johnson life"))




def convert_lowercase_to_uppercase(word):

	text = " "
	lowercase = 'abcdefghijklmnopqrstuvwxyz'
	uppercase = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
	
	
	for letter in word:
		
		if letter in lowercase:
			text+= uppercase [lowercase.index(letter)]
		else:
			text+= letter
			
	return text;
		
print (convert_lowercase_to_uppercase("the lord is good")); 
		
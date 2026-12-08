


def even_index():
				
	word = "Johnson"
	count =0
				
		
	for character in word:

		if ord(character) % 2 ==0:
						
			count+=1
		
				
	print(count)

	result = [] 
	for new_index in range(0, len (word), 2):
		
		result.append(word[new_index])
		
	print(result)
			
			
				
			
even_index()
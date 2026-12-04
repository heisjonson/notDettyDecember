

def array_reverse(words):
					
 
	reverse = [None] * len (words)
 
 
	for index in range(len(words)):
 
		reverse[len(words)-1-index]= words[index]
 
 
	return reverse;
 
 

text  = ["Semicolon", "After", "Johnson", "life"];
print(array_reverse(text))

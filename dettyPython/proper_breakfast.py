def proper_breakfast(numbers):
	
	for index in range(len(numbers)):
		if numbers[index] % 2 == 0:
			numbers[index] = True
		else:
			numbers[index] = False
	return numbers
	
numbers = [2, 5, 8, 9, 4, 11, 14]
print(proper_breakfast(numbers))
	
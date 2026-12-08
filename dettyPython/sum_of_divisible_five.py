




def sum_of_divisible_five():
	
	
	sum =0

	for count in range(1, 101):
		if count%5==0:
	
			sum+=count	
	
	return sum
		
print(sum_of_divisible_five())

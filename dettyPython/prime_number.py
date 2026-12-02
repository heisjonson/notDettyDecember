
counter =0
count =1
	
numbers = int(input("Enter a prime number: "))
				
		 
			
while  count <= numbers: 	
		
	if numbers % count == 0:
		counter+=1
	
	count+=1	
			
if counter == 2 and numbers > 1:	
	print("This is a Prime Number")	
				
		
else:
	print("This is not a Prime Number")	
				
current = 2
			
while current <= numbers:
		 
	counterTwo =0
	numberTwo =1
		
	while numberTwo <= current: 
			
		if current % numberTwo ==0:
			counterTwo+=1
				
		numberTwo+=1
			
		
	if counterTwo == 2:
		print(current, end=" ")
			
	current+=1
				 
	

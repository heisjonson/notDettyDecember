


def fibonacci_series():
	
	previous = 0
	beforePrevious = 1

	while beforePrevious < 100:
		
		print(beforePrevious)

		fibonacci = previous + beforePrevious

		previous = beforePrevious
            
		beforePrevious = fibonacci
         
         
fibonacci_series()
      
  
    
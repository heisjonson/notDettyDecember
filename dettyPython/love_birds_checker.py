


def love_birds_checker(male_flowers, female_flowers):
		
	if (male_flowers %2==0 and female_flowers % 2==0 or female_flowers % 2 !=0 and male_flowers %2 !=0):
			
		return "You are not in love"
			
	return "You are LoveBirds"
	
			
			
male_flowers = int(input("Male Numbers of petals "))

female_flowers = int(input("Female Numbers of petals "))
		
result = (love_birds_checker(male_flowers, female_flowers))	
	
print(result)
			
			
				
		
			
		
	
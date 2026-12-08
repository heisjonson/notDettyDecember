			
			
def bubble_sort(array):
	for index in range(len(array)-1):
		for new_index in range (len(array) - index -1):
			if array[new_index] > array[new_index+1]:
				temp = array[new_index +1]
				array[new_index +1] = array[new_index]
				array[new_index] = temp
					
				
	return array
	
def merge_array(array_one, array_two):
			
	array_one = bubble_sort(array_one)
	array_two = bubble_sort(array_two)
			
	new_array = []
		
	for index in range(len(array_one)):
		new_array.append(array_one[index])			

	for index in range(len(array_two)):
		new_array.append(array_two[index])			
		
	new_array = bubble_sort(new_array);
		
	return new_array;

	
array1 =[4, 8, 2, 1, 12, 7]
array2 = [3, 5, 6, 10, 9, 15]
print(merge_array(array1, array2))
		
		 
		
	
			
			
		
		function bubbleSort(array){
		for(let index =0; index < array.length-1; index++){
			for(let newIndex =0; newIndex < array.length -index-1; newIndex++){
				if(array[newIndex] > array[newIndex+1]){
					let temp = array[newIndex +1];
					array[newIndex +1] = array[newIndex];
					array[newIndex] = temp;
					
				}
				
			}
		}
		 return array;
	}
		function mergeArray(arrayOne, arrayTwo){
			
			arrayOne = bubbleSort(arrayOne);
			arrayTwo = bubbleSort(arrayTwo);
			
		let newArray = new Array(arrayOne.length + arrayTwo.length);
		let arrayIndex =0;
		
		for(let index =0; index < arrayOne.length; index++){
			newArray[arrayIndex] = arrayOne[index];
			arrayIndex++;
			
		}
		for(let index =0; index < arrayTwo.length; index++){
			newArray[arrayIndex] = arrayTwo[index];
			arrayIndex++;
			
		}
		newArray = bubbleSort(newArray);
		
		return newArray;

		}
			const array1 =[4, 8, 2, 1, 12, 7];
			const array2 = [3, 5, 6, 10, 9, 15];
			console.log(mergeArray(array1, array2));
		
		 
		
	
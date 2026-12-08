import java.util.Arrays;

	public class MergeSortArrays{
		public static void main(String[] args){
			

			int[] array1 ={4, 8, 2, 1, 12, 7};
			int[] array2 = {3, 5, 6, 10, 9, 15};
			System.out.println(Arrays.toString(mergeArray(array1, array2)));
			
		}
		public static int [] bubbleSort(int [] array){
		for(int index =0; index < array.length-1; index++){
			for(int newIndex =0; newIndex < array.length -index-1; newIndex++){
				if(array[newIndex] > array[newIndex+1]){
					int temp = array[newIndex +1];
					array[newIndex +1] = array[newIndex];
					array[newIndex] = temp;
					
				}
				
			}
		}
		 return array;
	}
		public static int [] mergeArray(int arrayOne[], int arrayTwo[]){
			
			arrayOne = bubbleSort(arrayOne);
			arrayTwo = bubbleSort(arrayTwo);
			
		int []  newArray = new int [arrayOne.length + arrayTwo.length];
		int arrayIndex =0;
		
		for(int index =0; index < arrayOne.length; index++){
			newArray[arrayIndex] = arrayOne[index];
			arrayIndex++;
			
		}
		for(int index =0; index < arrayTwo.length; index++){
			newArray[arrayIndex] = arrayTwo[index];
			arrayIndex++;
			
		}
		newArray = bubbleSort(newArray);
		
		return newArray;

		}
		
		 
		}
	
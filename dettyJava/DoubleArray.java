import java.util.Arrays;

	public class DoubleArray{
	public static void main(String[] args){

		int [] array = {4, 5, 8,};
		System.out.println(Arrays.toString(doubleArray(array)));
	}
	public static int [] doubleArray(int [] array){
		int [] newArray = new int[array.length *2];
		
		
		
		for(int index =0; index < array.length; index++){
			for(int newIndex =0; newIndex <newArray.length; newIndex++){
			 	
			newArray[index] = array[index];
			newArray[index + array.length] = array[index]*2;
				
					
				}
			 
			}
		
		
			return newArray;

	}
}
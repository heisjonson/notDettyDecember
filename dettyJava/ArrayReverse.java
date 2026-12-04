import java.util.Arrays;


	public class ArrayReverse{
		public static void main(String[] args){
			
      
     	 String[] text  = {"Semicolon", "After", "Johnson", "life"};
      	System.out.println(Arrays.toString(reverseArrays(text)));
      
      
      }
      
 			public static String[] reverseArrays(String[] words){
 
 
 			String[] reverse = new String[words.length];
 
 
 			for(int index=words.length-1; index>=0; index--){
 
 			reverse[words.length-1-index]= words[index];
  
 		
 		
 		}
 
 
  				return reverse;
 
 		}
 
	 }
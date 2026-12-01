import java.util.Arrays;



	public class ConvertToUpperCase{
		public static void main(String[] args){
			
			
			System.out.println(convertToUpperCase("the lord is good"));
			
		}
		
		public static String convertToUpperCase(String word){
			
			char [] letter = word.toCharArray();
			
			
			for (int index = 0; index < letter.length; index++){
		
				
				if (letter[index] >= 'a' && letter[index] <= 'z'){
					
					
					letter[index] = (char)(letter[index]-32);	
					
					
				} 
			}
			
			return new String (letter);
			
		}
	}
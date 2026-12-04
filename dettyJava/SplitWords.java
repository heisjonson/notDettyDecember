import java.util.Arrays;



	public class SplitWords{
		public static void main(String[] args){
			
			System.out.println(Arrays.toString(splitWord("Semicolon After Johnson life")));
		
		
	}
		
			public static String [] splitWord (String text){
			int spaces = 0;
			
			for (int index = 0; index < text.length(); index++){
				
				if (text.charAt(index) == ' '){
					
					spaces++;
				}
					
			} 
			
			String[] words = new String[spaces + 1];
			
			String word = " ";
			int position = 0;
			
			
			for (int index = 0; index < text.length(); index++){
				
				char letter = text.charAt(index);
				
				if (letter == ' '){
					
					words[position] = word;
					position++;
					word = "";
				}
				else{
					word = word + letter;
				}
			}
			words[position] = word;
			
			return words;
				
		}
			
		}


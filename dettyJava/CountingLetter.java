import java.util.Arrays;



	public class CountingLetter{
		public static void main(String[] args){
			
			System.out.println(countWord("Semicolon After Johnson life"));
		
		
	}
		
			public static int countWord (String text){
			
			int count = 0;
			String[] words = text.split(" ");
			
			for (int index = 0; index < words.length; index++){
				
				if (words[index].length() > 5){
					
					count++;
				}
					
			} 
				return count;
		}
	
		
				
	}
			
		


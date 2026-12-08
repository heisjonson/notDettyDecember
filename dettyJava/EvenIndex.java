import java.util.Arrays;

		public class EvenIndex{
			public static void main(String... args){
				
			String word = "Johnson";
			int count =0;
				
		
				for(int index =0; index < word.length(); index++){
					
					if(word.charAt(index) % 2 ==0){
						
						count+=1;
					}
		
				}
			System.out.println(count);
			
			String[] result = new String[(count+1/2)];
			
			int position =0;
			  
			  for(int newIndex =0; newIndex < word.length(); newIndex+=2){
			  	
			  	result[position++] = String.valueOf(word.charAt(newIndex));
			  }
			  System.out.println(Arrays.toString(result));
			
			}
				
			
		}
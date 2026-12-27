import java.util.Scanner;
public class The12DaysChristmasMaggi{
    public static void main(String[] args){
         Scanner input = new Scanner(System.in);
         System.out.print("Enter Number of Days (1-12): ");
           int value = input.nextInt();
           if(value < 1 || value > 12){
            System.out.println("Please enter a number from 1 to 12.");
            return;
           }
        
        String [] day = {"First", "Second", "Third", "Fourth", "Fifth", "Sixth", "Seventh", "Eighth", "Ninth", "Tenth", "Eleventh", "Twelth"}; 
        
        for(int index = value; index >=1; index--){
            System.out.printf("On the %s of Christmas, My MAGGI gave to me %n  ", day[index -1]);
            christmasSong(index);
            System.out.println();
        }
    }
    public static void christmasSong(int value){

        switch(value){
            case 12: System.out.println("Twelve pieces of grilled chicken,");
            case 11: System.out.println("Eleven portions of Ofada rice,");
            case 10: System.out.println("Ten puff-puffs,");
            case 9: System.out.println("Nine pieces of akara,");
            case 8: System.out.println("Eight pieces of suya,");
            case 7: System.out.println("Seven portions of moi moi,");
            case 6: System.out.println("Six plates of fried rice,");
            case 5: System.out.println("Five meat pies,");
            case 4: System.out.println("Four peppered turkey,");
            case 3: System.out.println("Three party jollof,");
            case 2: System.out.println("Two gizdodo,");
            case 1: 

            if (value == 1){
                System.out.println("Fufu with egusi,");
            }
            else{
                System.out.println("And Fufu with egusi");
            }
        }
    }
    

}
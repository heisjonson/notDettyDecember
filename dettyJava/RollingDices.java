import java.util.Random;
public class RollingDies{

    private static final Random randomNumbers = new Random();
    public static void main(String[] args){
        int firstDie = rollDies();
        int secondDie = rollDies();


        int [] frequency = possibleCombination(36_000_000);
        System.out.printf("%-6s%12s%n", "Dies", "Frequency");
        for(int index = 2; index < frequency.length; index++){
            System.out.printf("%-6d%, 12d%n", index, frequency[index]);

        }
        
    }
    public static  int rollDies(){
        return randomNumbers.nextInt(1, 7);
        }
    public static int [] possibleCombination(int totalRoll){
        int[] frequency = new int [13];
        for (int roll = 0; roll < totalRoll; roll++){
            frequency[rollDies() + rollDies()]++;
        }
        return frequency;
    } 
}
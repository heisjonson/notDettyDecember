import java.util.Random;
public class RollingDice{

    private static final Random randomNumbers = new Random();
    public static void main(String[] args){
        int firstDie = rollDice();
        int secondDie = rollDice();


        int [] frequency = possibleCombination(36_000_000);
        System.out.printf("%-6s%12s%n", "Dice", "Frequency");
        for(int index = 2; index < frequency.length; index++){
            System.out.printf("%-6d%, 12d%n", index, frequency[index]);

        }
        
    }
    public static  int rollDice(){
        return randomNumbers.nextInt(1, 7);
        }
    public static int [] possibleCombination(int totalRoll){
        int[] frequency = new int [13];
        for (int roll = 0; roll < totalRoll; roll++){
            frequency[rollDice() + rollDice()]++;
        }
        return frequency;
    } 
}
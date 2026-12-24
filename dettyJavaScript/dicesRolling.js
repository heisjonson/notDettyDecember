
const possibleCombination = 36_000_000;
    
    function rollDice(){
        return Math.floor(Math.random()*6)+1;
        }
    function countSum(totalRoll){
        const frequency = []
        for (let sum = 0; sum <= 12; sum++){
            frequency[sum] = 0;
}
        for (let roll = 0; roll < totalRoll; roll++){
            frequency[rollDice() + rollDice()]++;
        }
        return frequency;
    }
    const frequency = countSum(possibleCombination);
    console.log("Dices    Frequency");
    
    for (let dice = 2; dice <= 12; dice++){
        console.log(dice + "        " + frequency[dice]);
    }

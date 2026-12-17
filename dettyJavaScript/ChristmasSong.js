


        let day  = ["First", "Second", "Third", "Fourth", "Fifth", "Sixth", "Seventh", "Eighth", "Ninth", "Tenth", "Eleventh", "Twelveth"]; 
        
        for(let index = 0; index < day.length; index++){
            console.log(`On the ${day[index]} of Christmas, My true Love gave to me,`);
            christmasSong(index);
            console.log();
        }
    
   function christmasSong(value){

        switch(value){
            case 11: console.log("Twelve drummers drumming,");
            case 10: console.log("Eleven pipers piping,");
            case 9: console.log("Ten lords a-leaping,");
            case 8: console.log("Nine ladies dancing,");
            case 7: console.log("Eight maids a-milking,");
            case 6: console.log("even swans a-swimming,");
            case 5: console.log("Six geese a-laying,");
            case 4: console.log("Five golden rings,");
            case 3: console.log("Four calling birds,");
            case 2: console.log("Three French hens,");
            case 1: console.log("Two turtle doves,");
            case 0:

            if (value == 0){
                console.log("A partridge in a pear tree,");
            }
            else{
                console.log("And a partridge in a pear tree,");
            }
        }
    }
    


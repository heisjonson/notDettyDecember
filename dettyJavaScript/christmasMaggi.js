    const prompt = require(`prompt-sync`)();
       
         let value = Number (prompt("Enter Number of Days (1-12): "));
          
           if(value < 1 || value > 12){
            console.log("Please enter a number from 1 to 12.");
            return;
           }
        
        let day = ["First", "Second", "Third", "Fourth", "Fifth", "Sixth", "Seventh", "Eighth", "Ninth", "Tenth", "Eleventh", "Twelth"]; 
    
        for(let index = value; index >=1; index--){
           console.log(`On the ${day[index -1]} of Christmas, My MAGGI gave to me %n  ,`);
            christmasSong(index);
            console.log();
        }
    
    function christmasSong(value){

        switch(value){
            case 12: console.log("Twelve pieces of grilled chicken,");
            case 11: console.log("Eleven portions of Ofada rice,");
            case 10: console.log("Ten puff-puffs,");
            case 9: console.log("Nine pieces of akara,");
            case 8: console.log("Eight pieces of suya,");
            case 7: console.log("Seven portions of moi moi,");
            case 6: console.log("Six plates of fried rice,");
            case 5: console.log("Five meat pies,");
            case 4: console.log("Four peppered turkey,");
            case 3: console.log("Three party jollof,");
            case 2: console.log("Two gizdodo,");
            case 1: 

            if (value == 1){
                console.log("Fufu with egusi,");
            }
            else{
                console.log("And Fufu with egusi");
            }
        }
    }
    


day  = ["First", "Second", "Third", "Fourth", "Fifth", "Sixth", "Seventh", "Eighth", "Ninth", "Tenth", "Eleventh", "Twelth"]

value = int(input("Enter Number of Days (1-12): "))

song = [
"Fufu with egusi,",
"Two gizdodo,",
"Three party jollof,",
"Four peppered turkey,",
"Five meat pies,",
"Six plates of fried rice,",
"Seven portions of moi moi,",
"Eight pieces of suya,",
"Nine pieces of akara,",
"Ten puff-puffs,",
"Eleven portions of Ofada rice,",
"Twelve pieces of grilled chicken,",]

for gift in range(value, 0, -1):
    print(f"On the {day[gift -1]} of Christmas, my MAGGI gave to me")            
    for index in range(gift -1, -1, -1):
        if (index == 0 and gift == 1):
            print("Fufu with egusi,")
        elif(index == 0):
            print("And Fufu with egusi,")

        else:
            print(song[index])
    
    print()
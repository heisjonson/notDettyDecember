day  = ["First", "Second", "Third", "Fourth", "Fifth", "Sixth", "Seventh", "Eighth", "Ninth", "Tenth", "Eleventh", "Twelveth"]
 
song = [
    "A partridge in a pear tree",
    "Two turtle doves",
    "Three French hens",
    "Four calling birds",
    "Five golden rings",
    "Six geese a-laying",
    "Seven swans a-swimming",
    "Eight maids a-milking",
    "Nine ladies dancing",
    "Ten lords a-leaping",
    "Eleven pipers piping",
    "Twelve drummers drumming",]

for gift in range(1, 13):
    print(f"On the {day[gift -1]} of Christmas,")
    print("My true Love gave to me,")            
    for index in range(gift -1, -1, -1):
        if (index == 0 and gift == 1):
            print("A partridge in a pear tree")
        elif(index == 0):
            print("And a partridge in a pear tree")

        else:
            print(song[index])
    
print()
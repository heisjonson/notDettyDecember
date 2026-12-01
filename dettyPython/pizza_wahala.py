
number = int(print("Enter Number of guests: "))

# print("Enter Number of guests: ")
# number = int(input())

pizzaSize = 0
pricePerBox = 0
numberOfBoxes = 0
remaining = 0
price = 0

print("""
				Enter Type of Pizza
				
				1. Sapa Size
				2. Small Money
				3. Big Boys
				4. Odogwu
				
				""")

choice = int(input("Enter your Choice: "))

if choice ==1:
    pizzaSize = 4
    pricePerBox = 2500

elif choice == 2:
    pizzaSize =6
    pricePerBox = 2900

elif choice == 3:
    pizzaSize = 8
    pricePerBox = 4000

elif choice ==4:
    pizzaSize = 12
    pricePerBox = 5200

else:
    print("Invalid input")

if pizzaSize != 0:

    if number % pizzaSize == 0:
        numberOfBoxes = number // pizzaSize

    else:
        numberOfBoxes = (number // pizzaSize) + 1

    remaining = (numberOfBoxes* pizzaSize) - number

    price = numberOfBoxes* pricePerBox

    print("The Amount of boxes of pizza that should be bought is", numberOfBoxes)
    print("The remaining slices would be", remaining)
    print("The total price is", price)

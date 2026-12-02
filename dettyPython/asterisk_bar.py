
numbers = []
number = 0

while number != 22:

    number = int(input("Enter Number from 1 to 15 (22 to stop): "))

    if number >= 1 and number <= 15:
        numbers.append(number)

    elif number != 22:
        print("Invalid Number try again")


for digit in range(len(numbers)):

    result = str(numbers[digit]) + ": "

    for asterisk in range(numbers[digit]):
        result = result + " *"

    print(result)

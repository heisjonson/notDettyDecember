
def riders_logistics_services(numbers):

    base_pay = 5000
    total_pay =0

    if numbers < 0 or numbers > 100:
        print("Invalid Input")

    elif numbers >= 70:
        total_pay = (numbers* 500) + base_pay

    elif numbers >= 60 and numbers <= 69:
        total_pay = (numbers* 250) + base_pay

    elif numbers >= 50 and numbers <= 59:
        total_pay= (numbers * 200) + base_pay

    elif numbers < 50:
        total_pay = (numbers * 160) + base_pay

    return ("Your total deliveries is " + str(numbers) + " packages total Pay is " + str(total_pay))


numbers = int(input("How many packages did you deliver: "))
result = riders_logistics_services(numbers)
print(result)

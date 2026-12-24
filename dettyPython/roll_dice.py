import random

def roll_dice():
    return random.randint(1, 6)

frequency = [0] * 13
for roll in range(36_000_000):
    total = roll_dice() + roll_dice()
    frequency[total] += 1

print("Dice   Frequency")

for total in range(2, 13):
    print(total, "     ", frequency[total])
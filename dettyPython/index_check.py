


def index_check(number, check):
    for index in range(len(number)):
        if number[index] == check:
            return index
    return -1



number = [1, 10, 13, 3, 6]
print(index_check(number, 6))
print(index_check(number, 5))



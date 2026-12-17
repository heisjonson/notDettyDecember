def double_array(array):
    new_array = [0] * (len(array) * 2)

    for index in range(len(array)):
        new_array[index] = array[index]
        new_array[index + len(array)] = array[index] * 2

    return new_array


array = [4, 5, 8]
print(double_array(array))
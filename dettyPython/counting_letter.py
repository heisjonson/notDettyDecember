


def counting_letter(text):

    count = []

    words = text.split(" ")

    for index in range(len(words)):

        if len(words[index])> 5:

            count.append(words[index])

    return count


print(counting_letter("Semicolon After My life"))
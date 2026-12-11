# Problem: URI / beecrowd 1120
# https://judge.beecrowd.com/pt/problems/view/1120
dim = input().split(' ')

while not (dim[0] == '0' and dim[1] == '0'):
    dim[1] = dim[1].replace(dim[0], '')

    leading = True
    newStr = ""
    for c in dim[1]:
        if c == '0' and leading:
            continue
        newStr += c
        leading = False
    if newStr == "":
        print(0)
    else:
        print(newStr)

    dim = input().split(' ')
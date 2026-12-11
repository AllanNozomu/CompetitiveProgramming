# Problem: URI / beecrowd 1124
# https://judge.beecrowd.com/pt/problems/view/1124
dimensions = [int(n) for n in input().strip().split(' ')]

while(dimensions[0] != 0):
    diagonal = (dimensions[0] ** 2 + dimensions[1] ** 2) ** (1/2)
    print(diagonal)
    if diagonal > dimensions[2] + dimensions[3]:
        print("S")
    else:
        print("N")

    dimensions = [int(n) for n in input().strip().split(' ')]
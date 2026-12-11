# Problem: URI / beecrowd 1129
# https://judge.beecrowd.com/pt/problems/view/1129
n = int(input())
letters = ['A', 'B', 'C', 'D', 'E']

while n > 0:
    for i in range(n):
        notas = [int(n) for n in input().split(' ')]
        notas = [0 if n <= 127 else 1 for n in notas]

        pos = -1
        correct = True
        for i in range(len(notas)):
            if notas[i] == 0:
                if pos >= 0:
                    correct = False
                pos = i

        if correct and pos >= 0:
            print(letters[pos])
        else:
            print('*')

    n = int(input())
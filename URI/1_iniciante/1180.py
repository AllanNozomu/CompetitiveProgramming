# -*- coding: utf-8 -*-
# Problem: URI / beecrowd 1180
# https://judge.beecrowd.com/pt/problems/view/1180

positiosn = int(input())
numbers = [int(num.strip()) for num in input().split(" ") if num != ""]

smallest = (0, numbers[0])
for i in range(len(numbers)):
    if numbers[i] < smallest[1]:
        smallest = (i, numbers[i])

print(str.format("Menor valor: {}", smallest[1]))
print(str.format("Posicao: {}", smallest[0]))
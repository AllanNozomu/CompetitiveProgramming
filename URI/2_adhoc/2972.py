# Problem: URI / beecrowd 2972
# https://judge.beecrowd.com/pt/problems/view/2972
n = int(input())
n = '{:b}'.format(n)
print(1 << n.count('1'))
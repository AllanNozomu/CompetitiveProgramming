# -*- coding: utf-8 -*-
# Problem: URI / beecrowd 1061
# https://judge.beecrowd.com/pt/problems/view/1061

startD = int(input().replace("Dia ", ""))
startT = [int(x) for x in input().replace(": ", "").split(" ")]

endD = int(input().replace("Dia ", ""))
endT = [int(x) for x in input().replace(": ", "").split(" ")]


dDiff = endD - startD
hDiff = endT[0] - startT[0]
mDiff = endT[1] - startT[1]
sDiff = endT[2] - startT[2]

if (sDiff < 0):
    mDiff -= 1
    sDiff += 60

if (mDiff < 0):
    hDiff -= 1
    mDiff += 60

if (hDiff < 0):
    dDiff -= 1
    hDiff += 24

print(str.format("{} dia(s)", dDiff))
print(str.format("{} hora(s)", hDiff))
print(str.format("{} minuto(s)", mDiff))
print(str.format("{} segundo(s)", sDiff))
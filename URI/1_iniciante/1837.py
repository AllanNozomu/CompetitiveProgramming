# Problem: URI / beecrowd 1837
# https://judge.beecrowd.com/pt/problems/view/1837
nums = input().split(' ')
a = int(nums[0])
b = int(nums[1])

r = a % abs(b)

q = (a - r) // b

print(q, r)
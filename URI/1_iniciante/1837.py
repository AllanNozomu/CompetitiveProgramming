nums = input().split(' ')
a = int(nums[0])
b = int(nums[1])

r = a % abs(b)

q = (a - r) // b

print(q, r)
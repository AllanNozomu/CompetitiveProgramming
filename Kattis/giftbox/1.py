# Problem: Kattis: Giftbox (giftbox)
# https://open.kattis.com/problems/giftbox
n = int(input())

boxes = []
while n > 0:
    box = [int(n) for n in input().split(' ')]
    box.sort()
    boxes.append((box[0], box[1], box[2]))
    n -= 1

boxes.sort()
can = True
for i in range(1, len(boxes)):
    now = boxes[i]
    prev = boxes[i - 1]
    if prev[0] >= now[0] or prev[1] >= now[1] or prev[2] >= now[2]:
        can = False

if can:
    print('S')
else:
    print('N')
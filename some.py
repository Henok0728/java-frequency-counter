n = int(input())
m = list(map(int,input().split()))
m.sort()
s = len(m)//2
if len(m)%2 != 0:
    median = m[s]
else:
    median = m[s-1]
print(median)
first = [10, 20, 30]

second = first

second.append(40)

print("First:", first)
print("Second:", second)

print("First ID:", id(first))
print("Second ID:", id(second))

print("Equality:", first == second)
print("Identity:", first is second)
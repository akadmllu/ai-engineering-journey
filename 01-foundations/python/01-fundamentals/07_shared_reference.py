first = [10, 20, 30]

second = first

print("First ID:", id(first))
print("Second ID:", id(second))

print("Equality:", first == second)
print("Identity:", first is second)
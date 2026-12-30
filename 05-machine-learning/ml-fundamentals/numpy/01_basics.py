# What is NumPy?

# Consider a simple Python list
numbers = [1, 2, 3, 4, 5]

# Python repeated the list instead of multiplying each element by 2.
result = numbers * 2
print(result)

import numpy as np

numbers = np.array([1, 2, 3, 4, 5])

# NumPy performs element-wise mathematical operations.
result = numbers * 2
print(result)

# Why is this important in AI/ML?
# Imagine you have 1,000 training examples. Each example has 10 features.
# Instead of manually iterating through every value, 
# NumPy can perform mathematical operations on entire arrays.

# ---------------------------------------------

#Creating NumPy arrays

# A. One-dimensional array (1D)

arr = np.array([10, 20, 30, 40])

print(arr)
print(arr.ndim)
print(arr.shape)
print(arr.size)

# B. Two-dimensional array (2D)

arr = np.array([
    [10, 20, 30],
    [40, 50, 60]
])

print(arr)
print(arr.ndim)
print(arr.shape)
print(arr.size)

# C. Three-dimensional array (3D)

arr = np.array([
    [
        [1, 2, 3],
        [4, 5, 6]
    ],
    [
        [7, 8, 9],
        [10, 11, 12]
    ]
])

print(arr)
print(arr.ndim)
print(arr.shape)
print(arr.size)

# Others ways to create arrays

# Creates an array filled with zeros
np.zeros((2, 3))

# Creates an array filled with ones
np.ones((2, 3))

# Generates values from 0 to 9
np.arange(0, 10)
np.arange(0, 10, 2)
np.linspace(0, 10, 5)
import numpy as np

# 1. Indexing in a 1D array
arr = np.array([10, 20, 30, 40, 50])

print(arr[0])   # 10
print(arr[2])   # 30
print(arr[-1])  # 50
print(arr[-2])  # 40

# 2. Slicing in a 1D array
# Syntax : arr[start:stop:step]

arr = np.array([10, 20, 30, 40, 50, 60])
print(arr[1:4])     # [20 30 40]
print(arr[:3])      # [10 20 30]
print(arr[2:])      # [30 40 50 60]
print(arr[::2])     # [10 30 50]
print(arr[::-1])    # [60 50 40 30 20 10]

# 3. Indexing in a 2D array

arr = np.array([
    [10, 20, 30],
    [40, 50, 60],
    [70, 80, 90]
])

# In a 2D array, we use two indices:
# arr[row_index, column_index]

print(arr[0, 0])    # 10
print(arr[1, 2])    # 60
print(arr[2, 1])    # 80

# 4. Extracting complete rows and columns

# Extract a complete row:
print(arr[0, :])

# Extract a complete column:
print(arr[:, 0])

# Let's understand the colon:
# - arr[0, :] → Row 0, all columns.
# - arr[:, 1] → All rows, column 1.
# - arr[1, :] → Row 1, all columns.

print(arr) 
# 5. Selecting a submatrix
print(arr[0:2, 1:3])

# Breaking it down:
# - 0:2 → Rows 0 and 1.
# - 1:3 → Columns 1 and 2.

# 6. Practical ML example

# Let's assume the features are:
# - Column 0: Mathematics
# - Column 1: Science
# - Column 2: English

student = np.array([
    [80, 75, 90],
    [65, 70, 85],
    [90, 88, 95],
    [72, 80, 78]
])

# All Mathematic scores
print(student[:, 0])

# All English scores
print(student[:, 2])

# First student's scores
print(student[0, :])

# First two students
print(student[:2, :])

import numpy as np


# --------------------------------------------------
# 1. Define a reusable function to calculate
#    cosine similarity between two vectors
# --------------------------------------------------

def cosine_similarity(A, B):

    # Dot product measures how much two vectors
    # align with each other.
    # A higher positive dot product generally indicates
    # that the vectors point in similar directions.
    dot_product = np.dot(A, B)

    # Calculate the magnitude (Euclidean length) of vector A.
    # np.linalg.norm() calculates the square root of
    # the sum of squared vector components.
    magnitude_A = np.linalg.norm(A)

    # Calculate the magnitude (Euclidean length) of vector B.
    magnitude_B = np.linalg.norm(B)

    # Cosine similarity measures the cosine of the angle
    # between two vectors.
    #
    # Dividing the dot product by both magnitudes
    # normalizes the result, making it independent
    # of the vectors' absolute lengths.
    #
    # Result:
    # +1  -> Same direction
    #  0  -> Perpendicular directions
    # -1  -> Opposite directions
    similarity = dot_product / (magnitude_A * magnitude_B)

    # Return the calculated similarity score
    return similarity


# --------------------------------------------------
# 2. Define the reference vector
# --------------------------------------------------

# This is the vector against which all other vectors
# will be compared.
A = np.array([0.8, 0.6])


# --------------------------------------------------
# 3. Define vectors to compare with the reference vector
# --------------------------------------------------

# Dictionary contains three vectors representing
# different directional relationships with vector A.
vectors = {

    # Points in almost the same direction as A
    "Similar": np.array([0.7, 0.7]),

    # Perpendicular to A (cosine similarity approximately 0)
    "Different direction": np.array([-0.6, 0.8]),

    # Points in exactly the opposite direction to A
    "Opposite": np.array([-0.8, -0.6])
}


# --------------------------------------------------
# 4. Calculate and display cosine similarity
# --------------------------------------------------

# Iterate through each vector in the dictionary.
# name contains the dictionary key.
# B contains the corresponding NumPy vector.
for name, B in vectors.items():

    # Compare the reference vector A with the current vector B
    similarity = cosine_similarity(A, B)

    # Display the result rounded to 4 decimal places.
    # :.4f formats the floating-point number.
    print(f"{name}: {similarity:.4f}")

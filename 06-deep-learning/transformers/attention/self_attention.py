
# ============================================================
# STEP 1: ENVIRONMENT SETUP
# ============================================================

# Install NumPy from the terminal:
# pip install numpy

# NumPy provides arrays and matrix operations.
# We use it here to understand how self-attention works
# mathematically, without using a deep learning framework.

import numpy as np


# ============================================================
# STEP 2: CREATE INPUT MATRIX (X)
# ============================================================

# Assume we have 3 tokens.
# Each token is represented by 4 numerical features.
#
# Rows    = Tokens (3)
# Columns = Features per token (4)
#
# Therefore, X has shape (3, 4).

X = np.array([
    [1.0, 0.0, 1.0, 0.0],  # Token 1
    [0.0, 2.0, 0.0, 2.0],  # Token 2
    [1.0, 1.0, 1.0, 1.0]   # Token 3
])

print("Input matrix X:\n", X)
print("Input shape:", X.shape)


# ============================================================
# STEP 3: GENERATE QUERY (Q), KEY (K) AND VALUE (V)
# ============================================================

# W_Q, W_K and W_V are projection weight matrices.
#
# In a real Transformer, these weights are learned during training.
# Here, we manually define simple matrices for demonstration.
#
# X shape   = (3, 4)
# W_Q shape = (4, 2)
# W_K shape = (4, 2)
# W_V shape = (4, 2)
#
# Matrix multiplication:
# (3, 4) @ (4, 2) = (3, 2)
#
# Therefore, Q, K and V each have shape (3, 2).

W_Q = np.array([
    [1.0, 0.0],
    [0.0, 1.0],
    [1.0, 0.0],
    [0.0, 1.0],
])

W_K = np.array([
    [0.0, 1.0],
    [1.0, 0.0],
    [0.0, 1.0],
    [1.0, 0.0],
])

W_V = np.array([
    [1.0, 0.0],
    [0.0, 1.0],
    [1.0, 0.0],
    [0.0, 1.0],
])

# Project the input representations into Query, Key and Value spaces.
Q = X @ W_Q
K = X @ W_K
V = X @ W_V

print("Query (Q):\n", Q)
print("Key (K):\n", K)
print("Value (V):\n", V)


# ============================================================
# STEP 4: CALCULATE ATTENTION SCORES
# ============================================================

# Q represents what each token is looking for.
# K represents the features used to determine relevance.
# V contains the information that will be aggregated.
#
# Q shape   = (3, 2)
# K.T shape = (2, 3)
#
# Q @ K.T = (3, 2) @ (2, 3) = (3, 3)
#
# Each row represents one querying token.
# Each column represents a token it can attend to.
#
# Higher scores indicate greater compatibility between
# a Query and a Key.

scores = Q @ K.T

print("Raw attention scores:\n", scores)


# ============================================================
# STEP 5: SCALE ATTENTION SCORES AND APPLY SOFTMAX
# ============================================================

# d_k represents the dimension of each Key vector.
# Here, each Key has 2 features.
d_k = K.shape[1]

# Scale the raw scores by sqrt(d_k).
#
# Why?
# Large dot-product scores can cause Softmax to become
# excessively peaked. Scaling helps control their magnitude.

scaled_scores = scores / np.sqrt(d_k)

print("Scaled attention scores:\n", scaled_scores)


# Softmax converts scores into normalized attention weights.
#
# Each row sums to 1.
# Each weight is between 0 and 1.
#
# Subtracting the maximum value before exponentiation
# improves numerical stability and helps prevent overflow.

def softmax(x):

    # Find the maximum value in each row.
    # axis=-1 means operate along the last axis (columns).
    # keepdims=True retains the dimensions for broadcasting.
    exp_x = np.exp(
        x - np.max(x, axis=-1, keepdims=True)
    )

    # Normalize the exponentials so each row sums to 1.
    return exp_x / np.sum(exp_x, axis=-1, keepdims=True)


# Convert scaled scores into attention weights.
attention_weights = softmax(scaled_scores)

print("Attention weights:\n", attention_weights)


# Verify that each token's attention weights sum to 1.
# Expected output: [1. 1. 1.]
print("Row sums:", attention_weights.sum(axis=-1))


# ============================================================
# STEP 6: CALCULATE FINAL ATTENTION OUTPUT
# ============================================================

# Multiply attention weights by the Value matrix.
#
# Attention weights shape = (3, 3)
# V shape                = (3, 2)
#
# Output shape:
# (3, 3) @ (3, 2) = (3, 2)
#
# Each output row is a weighted combination of all
# Value vectors, based on the corresponding attention weights.

output = attention_weights @ V

print("Final attention output:\n", output)
print("Output shape:", output.shape)


# ============================================================
# KEY TAKEAWAY
# ============================================================

# Input X
#   ↓
# Generate Q, K, V
#   ↓
# Calculate Q @ K.T
#   ↓
# Scale scores by sqrt(d_k)
#   ↓
# Apply Softmax
#   ↓
# Obtain attention weights
#   ↓
# Multiply attention weights by V
#   ↓
# Final attention output

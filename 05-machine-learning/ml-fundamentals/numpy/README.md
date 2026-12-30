# NumPy Learning Roadmap

**Parent directory:** `05-machine-learning/ml-fundamentals/numpy`

**Objective:** Build practical NumPy proficiency for Machine Learning, Deep Learning and AI Engineering.

## Phase 1: NumPy Fundamentals

Priority: Essential

1. Introduction to NumPy
2. Python lists vs NumPy arrays
3. Creating arrays
   - `np.array()`
   - `np.zeros()`
   - `np.ones()`
   - `np.empty()`
   - `np.arange()`
   - `np.linspace()`
4. Understanding array properties
   - `ndim`
   - `shape`
   - `size`
   - `dtype`
5. Array data types and type conversion
6. One-dimensional, two-dimensional and three-dimensional arrays
7. Indexing and slicing
8. Negative indexing
9. Selecting rows and columns
10. Extracting submatrices

Practical outcome: Create and manipulate NumPy arrays confidently.

## Phase 2: Array Manipulation

Priority: Essential

1. Understanding dimensions and axes
   - `axis=0`
   - `axis=1`
   - `axis=-1`
2. `keepdims=True`
3. Reshaping arrays
   - `reshape()`
   - `flatten()`
   - `ravel()`
4. Transposing arrays
   - `transpose()`
   - `.T`
5. Adding and removing dimensions
   - `expand_dims()`
   - `squeeze()`
6. Array concatenation
   - `concatenate()`
   - `vstack()`
   - `hstack()`
7. Array splitting
   - `split()`
   - `vsplit()`
   - `hsplit()`

Practical outcome: Understand how array shapes and dimensions change during ML operations.

## Phase 3: Mathematical Operations

Priority: Essential

1. Arithmetic operations
   - Addition
   - Subtraction
   - Multiplication
   - Division
   - Power
2. Element-wise operations
3. Aggregation functions
   - `sum()`
   - `mean()`
   - `median()`
   - `std()`
   - `var()`
   - `min()`
   - `max()`
4. Mathematical functions
   - `sqrt()`
   - `exp()`
   - `log()`
   - `abs()`
5. Rounding functions
6. Cumulative operations
   - `cumsum()`
   - `cumprod()`

Practical outcome: Perform mathematical computations on datasets and numerical arrays.

## Phase 4: Broadcasting and Linear Algebra

Priority: Essential

1. Understanding broadcasting rules
2. Broadcasting with scalars
3. Broadcasting with vectors and matrices
4. Vector addition and multiplication
5. Dot product
6. Matrix multiplication
   - `np.dot()`
   - `np.matmul()`
   - `@` operator
7. Matrix transpose
8. Identity matrices
9. Matrix inverse
10. Determinant
11. Eigenvalues and eigenvectors

Practical outcome: Understand the mathematical operations behind ML algorithms and neural networks.

Note: Eigenvalues, eigenvectors and advanced matrix operations can be explored further in the mathematics track.

## Phase 5: Advanced NumPy Operations

Priority: Important

1. Boolean indexing
2. Conditional selection
   - `np.where()`
3. Advanced indexing
4. Sorting
   - `np.sort()`
   - `np.argsort()`
5. Finding indices
   - `np.argmax()`
   - `np.argmin()`
6. Unique elements
   - `np.unique()`
7. Random number generation
   - `np.random.default_rng()`
   - Random integers
   - Random distributions
8. Handling missing values
   - `np.nan`
   - `np.isnan()`
   - `np.nanmean()`

Practical outcome: Work with real-world datasets and implement data-processing operations.

## Phase 6: NumPy for Machine Learning

Priority: Essential

1. Representing datasets using NumPy
2. Feature matrices and target vectors
3. Feature scaling
   - Standardization
   - Normalization
4. Mean Squared Error (MSE)
5. Mean Absolute Error (MAE)
6. Linear regression from scratch
7. Gradient descent using NumPy
8. Logistic regression fundamentals
9. Sigmoid activation function
10. Softmax implementation
11. Cross-entropy loss
12. Vectorized ML computations

Practical outcome: Implement fundamental ML algorithms without relying on Scikit-learn.

## Final Milestone

Build a small Machine Learning implementation using NumPy.

The implementation should demonstrate:

- Dataset representation
- Feature processing
- Matrix operations
- Model predictions
- Loss calculation
- Gradient descent
- Model evaluation

You should be able to explain every major NumPy operation used in your implementation.
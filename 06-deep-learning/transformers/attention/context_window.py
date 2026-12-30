
# ============================================================
# STEP 1: LOAD THE TOKENIZER
# ============================================================

from transformers import AutoTokenizer

# Load the BERT tokenizer used in our previous practical.
tokenizer = AutoTokenizer.from_pretrained("bert-base-uncased")


# ============================================================
# STEP 2: CREATE A SAMPLE PROMPT
# ============================================================

prompt = """
You are an enterprise banking assistant.
Explain how a customer can reset their internet banking password.
Provide the steps in a simple and secure manner.
"""


# ============================================================
# STEP 3: TOKENIZE THE PROMPT
# ============================================================

# Convert the prompt into tokens.
tokens = tokenizer.tokenize(prompt)

# Count the number of tokens.
token_count = len(tokens)

print("Prompt:", prompt)
print("Tokens:", tokens)
print("Token count:", token_count)


# ============================================================
# STEP 4: GET THE COMPLETE ENCODING
# ============================================================

# Get token IDs and special tokens.
encoded = tokenizer(prompt)

print("Input token IDs:", encoded["input_ids"])
print("Total encoded tokens:", len(encoded["input_ids"]))

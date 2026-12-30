# Generative AI / LLM Engineering – Learning Roadmap

## Overview

This roadmap focuses on understanding modern Generative AI systems, Large Language Models (LLMs), their underlying architectures, training methodologies, inference mechanisms, application development, evaluation and optimization.

The objective is to develop practical Generative AI / LLM Engineering skills required to design, build, integrate, evaluate and optimize LLM-powered applications.

**Learning Approach:** Conceptual Understanding + Mathematics + Python Implementation + Practical Projects + Interview Preparation.

**Target Outcome:** Become proficient in designing and developing production-oriented LLM applications.

---

## Learning Objectives

By completing this roadmap, I should be able to:

- Understand Generative AI fundamentals and modern foundation models.
- Explain Transformer architecture and the internal working of LLMs.
- Understand tokenization, embeddings and semantic representations.
- Understand LLM pretraining, fine-tuning and alignment techniques.
- Understand autoregressive generation and inference optimization.
- Implement effective prompt engineering techniques.
- Integrate commercial LLM APIs into Python applications.
- Work with open-source LLMs using Hugging Face and Ollama.
- Implement structured outputs and function/tool calling.
- Understand multimodal LLM capabilities.
- Evaluate, benchmark and optimize LLM applications.
- Select appropriate models based on accuracy, latency, cost and requirements.
- Build practical LLM-powered applications.

---

# Learning Roadmap

## Phase 1 – Generative AI Fundamentals

**Objective:** Understand the foundations of Generative AI and the evolution of Large Language Models.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | Artificial Intelligence | AI fundamentals, applications | Not Started |
| 2 | Machine Learning | ML fundamentals, traditional ML approaches | Not Started |
| 3 | Deep Learning | Neural networks, deep learning fundamentals | Not Started |
| 4 | Generative AI | What is Generative AI, generative capabilities | Not Started |
| 5 | Generative vs Discriminative Models | Differences, use cases | Not Started |
| 6 | Traditional ML vs Generative AI | Key differences, applications | Not Started |
| 7 | Foundation Models | Concept, characteristics, applications | Not Started |
| 8 | Large Language Models | LLM fundamentals, capabilities | Not Started |
| 9 | Evolution of LLMs | Historical progression, modern models | Not Started |
| 10 | LLM Capabilities and Limitations | Strengths, limitations, hallucinations | Not Started |
| 11 | Real-world Applications | Common Generative AI use cases | Not Started |

**Expected Outcome:**

Understand what Generative AI is, how LLMs differ from traditional ML models and where foundation models fit into modern AI systems.

**Directory:** `llm-fundamentals/`

---

## Phase 2 – Tokenization

**Objective:** Understand how text is converted into tokens and numerical IDs that LLMs can process.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | Tokenization Fundamentals | What is tokenization, why it is required | Not Started |
| 2 | Tokens and Vocabulary | Tokens, vocabulary, token IDs | Not Started |
| 3 | Character-level Tokenization | Character-based splitting | Not Started |
| 4 | Word-level Tokenization | Word-based splitting | Not Started |
| 5 | Subword Tokenization | Subword concepts and trade-offs | Not Started |
| 6 | Byte Pair Encoding (BPE) | BPE algorithm and working | Not Started |
| 7 | WordPiece | WordPiece algorithm and working | Not Started |
| 8 | SentencePiece | SentencePiece fundamentals | Not Started |
| 9 | Tokenization in Modern LLMs | Practical tokenization behavior | Not Started |
| 10 | Token Counting | Token usage, context length | Not Started |

**Expected Outcome:**

Understand how text is broken into tokens, how token IDs are generated and why tokenization affects LLM input, context length and API cost.

**Directory:** `tokenization/`

---

## Phase 3 – Embeddings

**Objective:** Understand how tokens and text are represented as numerical vectors and how semantic relationships are captured.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | Embedding Fundamentals | What are embeddings, why they are required | Not Started |
| 2 | Word Embeddings | Word-to-vector representations | Not Started |
| 3 | Static vs Contextual Embeddings | Differences and use cases | Not Started |
| 4 | Dense Vector Representations | Vector dimensions, numerical representations | Not Started |
| 5 | Semantic Similarity | Meaning-based similarity | Not Started |
| 6 | Cosine Similarity | Formula, calculation, interpretation | Not Started |
| 7 | Sentence Embeddings | Sentence-level representations | Not Started |
| 8 | Contextual Embeddings | Context-dependent representations in Transformers | Not Started |
| 9 | Embedding Models | Embedding model fundamentals and applications | Not Started |

**Expected Outcome:**

Understand how embeddings represent semantic relationships and how text can be represented in vector space.

**Directory:** `embeddings/`

---

## Phase 4 – Transformer and LLM Architecture

**Objective:** Understand the internal architecture of modern LLMs, particularly decoder-only Transformer models.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | Sequence Models | Evolution of sequence models | Not Started |
| 2 | Recurrent Neural Networks | RNN conceptual overview, limitations | Not Started |
| 3 | Introduction to Transformers | Motivation, architecture overview | Not Started |
| 4 | Transformer Architecture | Main components and data flow | Not Started |
| 5 | Encoder vs Decoder | Differences and use cases | Not Started |
| 6 | Encoder-Decoder Architecture | Architecture and applications | Not Started |
| 7 | Encoder-only Models | Architecture and examples | Not Started |
| 8 | Decoder-only Models | Architecture and examples | Not Started |
| 9 | Self-Attention | Attention mechanism and intuition | Not Started |
| 10 | Query, Key and Value | Q, K, V representations | Not Started |
| 11 | Scaled Dot-Product Attention | Mathematical formulation and working | Not Started |
| 12 | Multi-Head Attention | Multiple attention heads | Not Started |
| 13 | Causal / Masked Self-Attention | Causal masking and autoregressive behavior | Not Started |
| 14 | Positional Information | Positional encoding and embeddings | Not Started |
| 15 | Rotary Position Embeddings | RoPE fundamentals | Not Started |
| 16 | Feed-Forward Networks | Position-wise feed-forward layers | Not Started |
| 17 | Residual Connections | Residual paths and their purpose | Not Started |
| 18 | Layer Normalization | Normalization and its role | Not Started |
| 19 | Decoder-only LLM Architecture | End-to-end architecture | Not Started |
| 20 | Autoregressive Language Modeling | Next-token prediction and sequence generation | Not Started |
| 21 | Modern LLM Architecture | High-level architecture of modern LLMs | Not Started |

**Expected Outcome:**

Understand how Transformers process sequences, how attention works and how decoder-only architectures generate text.

**Directory:** `transformer-architecture/`

---

## Phase 5 – LLM Training and Fine-tuning

**Objective:** Understand how LLMs are trained, adapted and aligned with human instructions.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | LLM Training Fundamentals | Training process and objectives | Not Started |
| 2 | Pretraining | Pretraining concepts and process | Not Started |
| 3 | Next Token Prediction | Training objective and working | Not Started |
| 4 | Training Data | Datasets, data preparation | Not Started |
| 5 | Loss Functions | Cross-entropy loss | Not Started |
| 6 | Training Pipeline | High-level training workflow | Not Started |
| 7 | Supervised Fine-tuning | SFT fundamentals | Not Started |
| 8 | Instruction Tuning | Instruction-following models | Not Started |
| 9 | Transfer Learning | Reusing pretrained models | Not Started |
| 10 | RLHF | Reinforcement Learning from Human Feedback | Not Started |
| 11 | Direct Preference Optimization | DPO fundamentals | Not Started |
| 12 | Parameter-Efficient Fine-tuning | PEFT concepts | Not Started |
| 13 | LoRA | Low-Rank Adaptation | Not Started |
| 14 | QLoRA | Quantized LoRA | Not Started |
| 15 | Model Quantization | Quantization fundamentals | Not Started |
| 16 | Fine-tuning Approaches | Full fine-tuning vs PEFT | Not Started |

**Expected Outcome:**

Understand the lifecycle of LLM training and how pretrained models are adapted for specific tasks.

**Directory:** `fine-tuning/`

---

## Phase 6 – LLM Inference and Text Generation

**Objective:** Understand how trained LLMs generate responses and how inference performance is optimized.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | LLM Inference Fundamentals | What is inference, training vs inference | Not Started |
| 2 | Prompt Processing | Input processing and tokenization | Not Started |
| 3 | Prefill Phase | Processing input tokens | Not Started |
| 4 | Decode Phase | Generating output tokens | Not Started |
| 5 | Autoregressive Generation | Sequential token generation | Not Started |
| 6 | Greedy Decoding | Greedy selection strategy | Not Started |
| 7 | Beam Search | Conceptual overview and limitations | Not Started |
| 8 | Temperature | Effect on token selection | Not Started |
| 9 | Top-K Sampling | Top-K decoding | Not Started |
| 10 | Top-P Sampling | Nucleus sampling | Not Started |
| 11 | Repetition Penalty | Reducing repetitive output | Not Started |
| 12 | Context Windows | Context length and limitations | Not Started |
| 13 | KV Cache | Key-value caching and benefits | Not Started |
| 14 | Inference Memory | Memory requirements and constraints | Not Started |
| 15 | Inference Optimization | Performance optimization techniques | Not Started |
| 16 | Batching | Batching and continuous batching | Not Started |
| 17 | Inference Metrics | Time to First Token (TTFT), Tokens Per Second (TPS) | Not Started |

**Expected Outcome:**

Understand how LLMs generate tokens, how decoding strategies affect output and how inference performance is measured and optimized.

**Directory:** `inference/`

---

## Phase 7 – Prompt Engineering

**Objective:** Learn to communicate effectively with LLMs through structured instructions and prompting techniques.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | Prompt Engineering Fundamentals | What is prompt engineering, why it matters | Not Started |
| 2 | Instruction Hierarchy | System, developer and user instructions | Not Started |
| 3 | Zero-shot Prompting | Zero-shot techniques | Not Started |
| 4 | One-shot Prompting | One-shot examples | Not Started |
| 5 | Few-shot Prompting | Few-shot examples and patterns | Not Started |
| 6 | Role Prompting | Assigning roles and responsibilities | Not Started |
| 7 | Contextual Prompting | Providing relevant context | Not Started |
| 8 | Instruction-based Prompting | Clear and structured instructions | Not Started |
| 9 | Chain-of-Thought | Concepts, applications and limitations | Not Started |
| 10 | Prompt Templates | Reusable prompt structures | Not Started |
| 11 | Prompt Variables | Dynamic prompt construction | Not Started |
| 12 | Prompt Chaining | Connecting multiple prompts | Not Started |
| 13 | Prompt Optimization | Improving prompt quality | Not Started |
| 14 | Prompt Injection | Understanding prompt injection risks | Not Started |
| 15 | Prompt Security | Prompt security best practices | Not Started |

**Expected Outcome:**

Design effective prompts, control model behavior and build reliable prompt-driven workflows.

**Directory:** `prompt-engineering/`

---

## Phase 8 – Working with Commercial LLM APIs

**Objective:** Learn to integrate commercial LLM providers into Python applications.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | LLM APIs | Introduction to LLM APIs | Not Started |
| 2 | OpenAI API | API fundamentals and usage | Not Started |
| 3 | API Authentication | API keys and authentication | Not Started |
| 4 | Environment Variables | Secure API key management | Not Started |
| 5 | Model Selection | Selecting appropriate models | Not Started |
| 6 | Request and Response | API request and response structure | Not Started |
| 7 | Conversation Management | Multi-turn conversations | Not Started |
| 8 | Streaming Responses | Streaming output handling | Not Started |
| 9 | Token Usage | Token usage tracking | Not Started |
| 10 | Cost Calculation | API usage and cost estimation | Not Started |
| 11 | Error Handling | API errors and exception handling | Not Started |
| 12 | Retries and Rate Limits | Retry strategies and rate limiting | Not Started |
| 13 | Asynchronous API Calls | Async API integration | Not Started |
| 14 | Structured API Responses | Structured response handling | Not Started |
| 15 | Production Integration | Reliable API integration patterns | Not Started |

**Expected Outcome:**

Build Python applications that interact with commercial LLM APIs reliably and efficiently.

**Directory:** `model-apis/`

---

## Phase 9 – Open-source LLMs

**Objective:** Understand, experiment with and integrate open-source LLMs.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | Open-source LLMs | Introduction and fundamentals | Not Started |
| 2 | Model Comparison | Commercial vs open-source models | Not Started |
| 3 | Hugging Face Ecosystem | Hugging Face overview | Not Started |
| 4 | Hugging Face Hub | Model discovery and repositories | Not Started |
| 5 | Transformers Library | Core concepts and usage | Not Started |
| 6 | Loading Models | Loading pretrained models | Not Started |
| 7 | Tokenizers Library | Tokenizer integration | Not Started |
| 8 | Model Inference | Inference using Transformers | Not Started |
| 9 | Local Model Execution | Running models locally | Not Started |
| 10 | Ollama | Local model runtime and integration | Not Started |
| 11 | Model Formats | Model formats and quantization | Not Started |
| 12 | Hardware Requirements | GPU vs CPU inference | Not Started |
| 13 | Memory Requirements | Hardware and memory constraints | Not Started |
| 14 | Local Integration | Integrating local models into applications | Not Started |
| 15 | Model Comparison | Comparing open-source models | Not Started |

**Expected Outcome:**

Download, run, experiment with and integrate open-source LLMs into applications.

**Directory:** `open-source-models/`

---

## Phase 10 – LLM Application Development

**Objective:** Build practical LLM-powered applications using structured responses, tools and modern application frameworks.

### Structured Outputs

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | Structured Outputs | Fundamentals and use cases | Not Started |
| 2 | JSON Mode | Generating JSON responses | Not Started |
| 3 | JSON Schema | Schema definition and constraints | Not Started |
| 4 | Schema Validation | Validating model responses | Not Started |
| 5 | Pydantic Integration | Data models and validation | Not Started |
| 6 | Invalid Responses | Handling malformed outputs | Not Started |
| 7 | Information Extraction | Extracting structured data from text | Not Started |

**Directory:** `structured-outputs/`

### Function and Tool Calling

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | Function Calling | Fundamentals and use cases | Not Started |
| 2 | Function vs Tool Calling | Differences and terminology | Not Started |
| 3 | Tool Definitions | Tool schemas and definitions | Not Started |
| 4 | Tool Selection | How LLMs select tools | Not Started |
| 5 | Tool Execution | Tool execution flow | Not Started |
| 6 | Tool Responses | Returning results to the LLM | Not Started |
| 7 | Multiple Tool Calls | Handling multiple calls | Not Started |
| 8 | Error Handling | Tool failures and recovery | Not Started |
| 9 | Tool-enabled Applications | Building practical applications | Not Started |

**Directory:** `function-calling/`

### Multimodal LLMs

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | Multimodal AI | Introduction and fundamentals | Not Started |
| 2 | Text and Image Inputs | Processing multimodal inputs | Not Started |
| 3 | Vision-Language Models | Vision-language model fundamentals | Not Started |
| 4 | Audio Input and Output | Audio processing capabilities | Not Started |
| 5 | Speech Processing | Speech-to-text and text-to-speech | Not Started |
| 6 | Video Understanding | Video input and understanding | Not Started |
| 7 | Multimodal Applications | Common application patterns | Not Started |

### LLM Frameworks

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | LangChain | Introduction and core concepts | Not Started |
| 2 | LlamaIndex | Introduction and core concepts | Not Started |
| 3 | Framework Comparison | Frameworks vs direct API integration | Not Started |
| 4 | Framework Selection | Selecting the right framework | Not Started |

**Expected Outcome:**

Build LLM-powered applications that can return structured data, execute tools and process multimodal inputs.

**Directories:** `structured-outputs/`, `function-calling/`

---

## Phase 11 – LLM Evaluation and Optimization

**Objective:** Learn to measure LLM quality, reliability, performance and operational efficiency.

| # | Topic | Subtopics | Status |
|---|---|---|---|
| 1 | LLM Hallucinations | Understanding hallucinations and their causes | Not Started |
| 2 | Factual Accuracy | Measuring factual correctness | Not Started |
| 3 | Evaluation Datasets | Creating and using evaluation datasets | Not Started |
| 4 | Model Evaluation | Evaluation fundamentals | Not Started |
| 5 | Evaluation Metrics | Common LLM evaluation metrics | Not Started |
| 6 | Perplexity | Perplexity and interpretation | Not Started |
| 7 | BLEU and ROUGE | Traditional text evaluation metrics | Not Started |
| 8 | Semantic Similarity | Semantic evaluation metrics | Not Started |
| 9 | LLM-as-a-Judge | Model-based evaluation | Not Started |
| 10 | Human Evaluation | Human review and assessment | Not Started |
| 11 | Automated Evaluation | Automated evaluation workflows | Not Started |
| 12 | Guardrails | Guardrail fundamentals | Not Started |
| 13 | Input and Output Validation | Validation strategies | Not Started |
| 14 | Content Filtering | Content safety and filtering | Not Started |
| 15 | Latency Optimization | Improving response latency | Not Started |
| 16 | Cost Optimization | Reducing LLM application costs | Not Started |
| 17 | Token Optimization | Efficient token usage | Not Started |
| 18 | Model Benchmarking | Benchmarking models | Not Started |
| 19 | Model Selection | Accuracy, latency and cost trade-offs | Not Started |
| 20 | Production Considerations | Reliability and operational considerations | Not Started |

**Expected Outcome:**

Evaluate LLMs systematically and make informed decisions about model quality, reliability, cost and performance.

**Directory:** `llm-evaluation/`

---

## Phase 12 – Practical LLM Engineering Projects

**Objective:** Consolidate theoretical knowledge through hands-on projects.

### Project 1 – LLM-powered Assistant

| # | Task | Status |
|---|---|---|
| 1 | Integrate an LLM API | Not Started |
| 2 | Implement conversation management | Not Started |
| 3 | Implement streaming responses | Not Started |
| 4 | Handle API failures and retries | Not Started |
| 5 | Track token usage and cost | Not Started |

### Project 2 – Structured Information Extraction

| # | Task | Status |
|---|---|---|
| 1 | Extract structured information from unstructured text | Not Started |
| 2 | Implement JSON Schema | Not Started |
| 3 | Integrate Pydantic validation | Not Started |
| 4 | Handle invalid model outputs | Not Started |
| 5 | Implement robust error handling | Not Started |

### Project 3 – Function Calling Application

| # | Task | Status |
|---|---|---|
| 1 | Define application tools | Not Started |
| 2 | Integrate LLM function calling | Not Started |
| 3 | Execute selected tools | Not Started |
| 4 | Return tool results to the LLM | Not Started |
| 5 | Implement multiple tool interactions | Not Started |

### Project 4 – Open-source LLM Application

| # | Task | Status |
|---|---|---|
| 1 | Download and configure an open-source model | Not Started |
| 2 | Run inference using Hugging Face or Ollama | Not Started |
| 3 | Integrate the model into a Python application | Not Started |
| 4 | Compare performance against a commercial model | Not Started |

### Project 5 – LLM Evaluation and Benchmarking

| # | Task | Status |
|---|---|---|
| 1 | Create an evaluation dataset | Not Started |
| 2 | Evaluate multiple LLMs | Not Started |
| 3 | Compare response quality | Not Started |
| 4 | Measure latency and token consumption | Not Started |
| 5 | Compare cost and performance | Not Started |
| 6 | Document model-selection decisions | Not Started |

**Expected Outcome:**

Build a portfolio of practical LLM engineering projects demonstrating the ability to develop, integrate, evaluate and optimize LLM-powered applications.

**Directory:** `projects/`

---

# Practical Learning Methodology

Each topic will follow a structured learning approach.

1. **Conceptual Understanding:** Understand the concept and why it exists.
2. **Internal Working:** Understand the underlying mechanisms and architecture.
3. **Mathematical Foundation:** Cover relevant mathematics wherever necessary.
4. **Python Implementation:** Implement concepts using Python.
5. **Practical Exercises:** Solve hands-on problems.
6. **Interview Preparation:** Prepare technical interview questions and explanations.
7. **Knowledge Checkpoint:** Validate understanding before moving forward.
8. **Documentation:** Maintain notes and update progress in the respective README files.

## Progress Tracking

Each topic will be tracked using the following statuses:

| Status | Meaning |
|---|---|
| Not Started | Topic has not been covered |
| In Progress | Currently learning or implementing |
| Needs Revision | Covered once but requires further revision |
| Completed | Concept understood, exercises completed and knowledge validated |

---

# Directory Structure

```text
07-generative-ai/
│
├── README.md
│
├── llm-fundamentals/
│   └── README.md
│
├── tokenization/
│   └── README.md
│
├── embeddings/
│   └── README.md
│
├── transformer-architecture/
│   └── README.md
│
├── fine-tuning/
│   └── README.md
│
├── inference/
│   └── README.md
│
├── prompt-engineering/
│   └── README.md
│
├── model-apis/
│   └── README.md
│
├── open-source-models/
│   └── README.md
│
├── structured-outputs/
│   └── README.md
│
├── function-calling/
│   └── README.md
│
├── llm-evaluation/
│   └── README.md
│
└── projects/
    └── README.md
```

---

# Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Python |
| LLM APIs | OpenAI API |
| Model Ecosystem | Hugging Face |
| Local LLM Runtime | Ollama |
| Deep Learning Framework | PyTorch |
| LLM Frameworks | LangChain, LlamaIndex |
| Data Validation | Pydantic |
| Development Tools | VS Code, Jupyter Notebook, Git |

---

# Estimated Timeline

| Phase | Estimated Duration |
|---|---:|
| 1. Generative AI Fundamentals | 1 week |
| 2. Tokenization | 0.5–1 week |
| 3. Embeddings | 0.5–1 week |
| 4. Transformer Architecture | 2–3 weeks |
| 5. LLM Training and Fine-tuning | 2–3 weeks |
| 6. LLM Inference | 1–2 weeks |
| 7. Prompt Engineering | 1 week |
| 8. Commercial LLM APIs | 1–2 weeks |
| 9. Open-source LLMs | 1–2 weeks |
| 10. LLM Application Development | 2–3 weeks |
| 11. Evaluation and Optimization | 1–2 weeks |
| 12. Practical Projects | 2–3 weeks |

**Estimated Total Duration:** Approximately 14–19 weeks, depending on study pace, implementation depth and overlap between phases.

**Recommended Study Time:** 5–7 hours per week.

---

# Scope Boundaries – Other Learning Tracks

To avoid duplication, certain topics will be covered in dedicated learning tracks.

| Topic | Dedicated Learning Track |
|---|---|
| Mathematics for AI | Mathematics & Data Science |
| NumPy | NumPy |
| Machine Learning Algorithms | Machine Learning |
| Neural Networks and Backpropagation | Deep Learning / PyTorch |
| Advanced RAG | RAG Engineering |
| Vector Databases | RAG Engineering |
| Advanced Chunking and Retrieval | RAG Engineering |
| RAG Evaluation | RAG Engineering |
| AI Agents | Agentic AI |
| MCP | Agentic AI / MCP |
| Agent Orchestration | Agentic AI |
| AI System Architecture | AI System Design |
| Deployment and Model Monitoring | MLOps / LLMOps |

**Scope Notes:**

- RAG will be introduced only at a conceptual level when discussing LLM application patterns. Its implementation, retrieval strategies and advanced engineering will be covered in the dedicated RAG Engineering track.
- Function calling and tool execution fundamentals remain part of this roadmap because they are essential LLM capabilities and prerequisites for understanding agentic systems.
- Advanced agent orchestration and MCP implementations belong to the Agentic AI / MCP track.

---

# Completion Criteria

This roadmap will be considered completed when I can:

- [ ] Explain modern LLM architecture from fundamentals.
- [ ] Explain how LLMs are pretrained and fine-tuned.
- [ ] Understand tokenization, embeddings and inference.
- [ ] Explain different text-generation strategies.
- [ ] Integrate commercial LLM APIs into Python applications.
- [ ] Run and integrate open-source LLMs.
- [ ] Implement structured outputs and function calling.
- [ ] Understand multimodal LLM applications.
- [ ] Evaluate LLM quality and performance.
- [ ] Optimize LLM applications for cost and latency.
- [ ] Complete the planned practical projects.
- [ ] Explain LLM engineering decisions confidently in technical interviews.

---

## Final Learning Goal

Develop the knowledge and practical engineering skills required to work as a **Generative AI / LLM Engineer**, capable of understanding modern LLMs, integrating them into software systems, building reliable applications and optimizing them for real-world production requirements.

**Learning Philosophy:** Understand the fundamentals, implement the concepts, build real applications and develop the ability to explain every engineering decision.
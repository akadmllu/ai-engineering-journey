# RAG & Agentic AI Engineering

## Overview

This section focuses on building intelligent AI applications using Retrieval-Augmented Generation (RAG), AI Agents, Multi-Agent Systems, and the Model Context Protocol (MCP).

The objective is to develop the skills required to design, build, evaluate, and deploy production-ready AI applications.

## Learning Objectives

- Understand RAG architecture and its components.
- Build document ingestion and retrieval pipelines.
- Work with embeddings and vector databases.
- Implement advanced retrieval strategies.
- Understand AI agent architecture and reasoning.
- Implement tool calling and agent orchestration.
- Learn LangChain and LangGraph.
- Build MCP servers and clients.
- Develop multi-agent applications.
- Implement evaluation, guardrails, and observability.
- Build production-ready RAG and Agentic AI projects.

## Prerequisites

- Python programming fundamentals.
- Basic understanding of OOP and software development.
- Basic understanding of APIs and HTTP.
- Generative AI and LLM fundamentals.
- Basic understanding of embeddings and vector representations.
- Basic understanding of JSON and REST APIs.
- Git and GitHub fundamentals.

---

# Directory Structure

```text
08-rag-and-agentic-ai/
│
├── README.md
│
├── rag/
│   ├── README.md
│   ├── document-ingestion/
│   ├── chunking/
│   ├── similarity-search/
│   ├── vector-databases/
│   ├── advanced-rag/
│   ├── hybrid-search/
│   ├── reranking/
│   ├── evaluation/
│   ├── retrieval-evaluation/
│   └── rag-observability/
│
├── agentic-ai/
│   ├── README.md
│   ├── agents/
│   ├── workflows/
│   ├── tool-calling/
│   ├── orchestration/
│   ├── mcp/
│   ├── multi-agent-systems/
│   ├── human-in-the-loop/
│   ├── guardrails/
│   ├── evaluation/
│   └── agent-evaluation/
│
└── projects/
    └── README.md
```

---

# Learning Roadmap

# Part 1: RAG Engineering

## Phase 1: RAG Fundamentals

**Objective:** Understand how LLM applications retrieve external knowledge and generate context-aware responses.

### Topics

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Introduction to RAG | Definition, purpose, motivation and applications | Not Started |
| 2 | Traditional LLM vs RAG | Knowledge limitations, external knowledge and RAG advantages | Not Started |
| 3 | RAG Architecture | Components, data flow, retrieval and generation pipeline | Not Started |
| 4 | Document Ingestion | Document loading, parsing, extraction and preprocessing | Not Started |
| 5 | Document Loaders | PDF, TXT, Markdown, CSV, JSON and web documents | Not Started |
| 6 | Text Splitting and Chunking | Chunk size, overlap, separators and chunking fundamentals | Not Started |
| 7 | Embeddings | Embedding models, vector representations and embedding dimensions | Not Started |
| 8 | Similarity Search | Cosine similarity, dot product and Euclidean distance | Not Started |
| 9 | Vector Databases | Vector storage, indexing, insertion and retrieval | Not Started |
| 10 | Retrieval Pipelines | Query processing, retrieval and document selection | Not Started |
| 11 | Context Injection | Retrieved context, prompt construction and context management | Not Started |
| 12 | Response Generation | Grounded generation, answer construction and source attribution | Not Started |

### Practical Exercises

1. Build a basic document Q&A application.
2. Implement semantic search.
3. Build a PDF-based question-answering system.
4. Implement a basic RAG pipeline using Python.
5. Experiment with different embedding models.

**Directory:** `rag/`

## Phase 2: Advanced RAG

**Objective:** Improve retrieval accuracy, relevance, and overall RAG performance.

### Topics

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Advanced Chunking | Semantic chunking, recursive splitting and structure-aware chunking | Not Started |
| 2 | Metadata Management | Metadata extraction, tagging and metadata filtering | Not Started |
| 3 | Hybrid Search | Combining lexical and semantic retrieval | Not Started |
| 4 | BM25 Retrieval | Term frequency, inverse document frequency and BM25 scoring | Not Started |
| 5 | Query Transformation | Query rewriting, normalization and transformation | Not Started |
| 6 | Query Expansion | Expanding queries with related terms and concepts | Not Started |
| 7 | Multi-Query Retrieval | Generating multiple queries and combining retrieval results | Not Started |
| 8 | Reranking | Cross-encoders, relevance scoring and document reranking | Not Started |
| 9 | Context Compression | Reducing irrelevant context and selecting useful information | Not Started |
| 10 | Parent-Child Retrieval | Parent documents, child chunks and hierarchical retrieval | Not Started |
| 11 | Advanced RAG Architectures | Modular RAG, routing, adaptive retrieval and corrective RAG | Not Started |
| 12 | Retrieval Optimization | Improving recall, precision, relevance and retrieval efficiency | Not Started |

**Directory:** `rag/`

## Phase 3: RAG Evaluation and Observability

**Objective:** Measure and improve retrieval accuracy, response quality, and overall RAG performance.

### Topics

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | RAG Evaluation Fundamentals | Evaluation objectives, datasets and evaluation pipelines | Not Started |
| 2 | Retrieval Evaluation | Retrieval quality, relevance and ranking evaluation | Not Started |
| 3 | Precision and Recall | Precision@K, Recall@K and retrieval effectiveness | Not Started |
| 4 | Mean Reciprocal Rank | MRR calculation and ranking quality | Not Started |
| 5 | Normalized Discounted Cumulative Gain | DCG, NDCG and relevance-based ranking | Not Started |
| 6 | Faithfulness | Grounded answers and factual consistency with retrieved context | Not Started |
| 7 | Answer Relevance | Measuring relevance and completeness of generated answers | Not Started |
| 8 | Context Relevance | Evaluating retrieved context quality and relevance | Not Started |
| 9 | RAG Evaluation Frameworks | RAGAS and custom evaluation pipelines | Not Started |
| 10 | LLM-as-a-Judge | Model-based evaluation, scoring and limitations | Not Started |
| 11 | Tracing and Observability | Retrieval traces, model calls, latency and execution monitoring | Not Started |
| 12 | Performance Optimization | Retrieval latency, token consumption and resource optimization | Not Started |

**Tools:**
- RAGAS
- LangSmith
- Custom evaluation pipelines

**Directories:** `rag/evaluation/`, `rag/retrieval-evaluation/`, `rag/rag-observability/`

---

# Part 2: Agentic AI Engineering

## Phase 4: Agentic AI Fundamentals

**Objective:** Understand how AI agents reason, plan, execute tasks, and interact with external systems.

### Topics

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Introduction to Agentic AI | Definition, purpose, characteristics and applications | Not Started |
| 2 | LLMs vs AI Agents | Traditional LLM applications, autonomous agents and differences | Not Started |
| 3 | AI Agent Architecture | Model, instructions, tools, memory, state and execution environment | Not Started |
| 4 | Agent Execution Loop | Observe, reason, decide, act and observe cycles | Not Started |
| 5 | Reasoning Patterns | Reasoning, planning, decision-making and execution | Not Started |
| 6 | ReAct Architecture | Reasoning and Acting, thought-action-observation cycle | Not Started |
| 7 | Task Decomposition | Breaking complex tasks into smaller executable tasks | Not Started |
| 8 | Agent Planning | Goal definition, planning strategies and task sequencing | Not Started |
| 9 | Autonomous Execution | Agent autonomy, bounded execution and stopping conditions | Not Started |
| 10 | Agent State and Context | State representation, context management and execution history | Not Started |
| 11 | Agent Memory | Short-term memory, long-term memory and external memory | Not Started |
| 12 | Agent Design Patterns | Reactive, planner-executor, router and supervisor patterns | Not Started |
| 13 | Agent Limitations | Hallucinations, unreliable execution, looping and unpredictable behaviour | Not Started |

**Directories:** `agentic-ai/agents/`, `agentic-ai/workflows/`

## Phase 5: LangChain and Agent Development

**Objective:** Build practical AI agents using LangChain and integrate them with models, tools and external systems.

### Topics

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | LangChain Architecture | Framework architecture, ecosystem and core abstractions | Not Started |
| 2 | Chat Models | Model integration, invocation, configuration and responses | Not Started |
| 3 | Messages | System, Human and AI messages, message handling | Not Started |
| 4 | Prompt Templates | Prompt construction, variables and reusable templates | Not Started |
| 5 | Structured Outputs | Schemas, Pydantic models and structured response generation | Not Started |
| 6 | Tool Definitions | Tool descriptions, input schemas and output formats | Not Started |
| 7 | Tool Calling | Tool binding, tool selection, invocation and result handling | Not Started |
| 8 | Agent Creation | Agent initialization, instructions and execution | Not Started |
| 9 | Agent Execution | Agent invocation, execution loops and results | Not Started |
| 10 | Short-Term Memory | Conversation history, message management and state | Not Started |
| 11 | Multimodal Messages | Image, audio and multimodal message handling | Not Started |
| 12 | Agent Debugging | Execution traces, intermediate steps and error analysis | Not Started |
| 13 | External Integrations | Python functions, REST APIs, databases and external services | Not Started |

### Practical Implementation

- Build a personal assistant.
- Build a tool-calling agent.
- Build a research assistant.
- Build an agent that interacts with REST APIs.

**Frameworks:**
- LangChain
- LangChain Ollama integration

**Directory:** `agentic-ai/agents/`, `agentic-ai/tool-calling/`

## Phase 6: LangGraph and Agent Orchestration

**Objective:** Build stateful, controllable, and reliable agent workflows.

### Topics

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | LangGraph Fundamentals | Purpose, architecture and relationship with LangChain | Not Started |
| 2 | Graph Architecture | Graphs, nodes, edges and execution flow | Not Started |
| 3 | State Management | State schemas, updates and reducers | Not Started |
| 4 | Nodes | Node functions, execution and state transformations | Not Started |
| 5 | Edges | Normal edges, conditional edges and routing | Not Started |
| 6 | Graph Compilation | Graph construction, compilation and invocation | Not Started |
| 7 | Cycles and Loops | Cyclic workflows, iterative execution and termination | Not Started |
| 8 | Conditional Routing | Dynamic routing and decision-based execution | Not Started |
| 9 | Checkpointing | Checkpoints, state snapshots and recovery | Not Started |
| 10 | Persistence | State persistence, thread management and conversation continuity | Not Started |
| 11 | Interrupts | Execution interruption, resumption and approval workflows | Not Started |
| 12 | Subgraphs | Nested workflows, reusable graphs and hierarchical execution | Not Started |
| 13 | Workflow Patterns | Sequential, parallel, conditional and iterative workflows | Not Started |
| 14 | Planner-Executor Pattern | Planning, task execution and result aggregation | Not Started |
| 15 | Agent Orchestration | Coordinating multiple steps and agent execution | Not Started |
| 16 | LangGraph Studio | Workflow visualization, debugging and inspection | Not Started |
| 17 | Error Handling and Recovery | Exceptions, retries, fallbacks and workflow recovery | Not Started |

### Practical Implementation

- Build a stateful agent.
- Implement conditional agent workflows.
- Build a planner-executor application.
- Implement checkpointing and persistence.
- Build a human-approval workflow.

**Framework:** LangGraph

**Directories:** `agentic-ai/orchestration/`, `agentic-ai/workflows/`

## Phase 7: Model Context Protocol (MCP)

**Objective:** Understand and implement standardized communication between AI applications and external tools and resources.

### Topics

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Introduction to MCP | Definition, purpose, use cases and problems addressed | Not Started |
| 2 | MCP Architecture | Protocol architecture, communication flow and components | Not Started |
| 3 | MCP Host | Host responsibilities and application integration | Not Started |
| 4 | MCP Client | Client responsibilities, connections and session management | Not Started |
| 5 | MCP Server | Server responsibilities and capability exposure | Not Started |
| 6 | MCP Lifecycle | Initialization, capability negotiation and shutdown | Not Started |
| 7 | MCP Transports | stdio and Streamable HTTP | Not Started |
| 8 | MCP Tools | Tool discovery, schemas, invocation and results | Not Started |
| 9 | MCP Resources | Resource discovery, reading and contextual data | Not Started |
| 10 | MCP Prompts | Prompt discovery, templates and arguments | Not Started |
| 11 | MCP Notifications | Notifications and protocol event handling | Not Started |
| 12 | MCP Server Development | Building custom MCP servers using Python | Not Started |
| 13 | MCP Client Development | Connecting clients to MCP servers | Not Started |
| 14 | MCP Integration | Connecting LangChain/LangGraph agents with MCP | Not Started |
| 15 | MCP Security | Authentication, authorization, permissions and trust boundaries | Not Started |
| 16 | MCP Deployment | Local and remote server deployment and configuration | Not Started |
| 17 | MCP Debugging | MCP Inspector, logging, protocol errors and troubleshooting | Not Started |

### Practical Implementation

- Build a custom MCP server.
- Implement an MCP client.
- Expose Python functions as MCP tools.
- Connect an AI agent to local MCP servers.
- Build an MCP-powered personal assistant.

**Technology:**
- Python
- MCP Python SDK
- FastMCP
- LangChain / LangGraph integrations

**Directory:** `agentic-ai/mcp/`

## Phase 8: Multi-Agent Systems

**Objective:** Design systems where multiple specialized agents collaborate to complete complex tasks.

### Topics

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Multi-Agent Fundamentals | Definition, motivation, use cases and architecture | Not Started |
| 2 | Single-Agent vs Multi-Agent | Differences, benefits, limitations and trade-offs | Not Started |
| 3 | Multi-Agent Architecture | Agent roles, responsibilities and system organization | Not Started |
| 4 | Supervisor Architecture | Supervisor agents, delegation and result aggregation | Not Started |
| 5 | Hierarchical Agents | Parent-child relationships and hierarchical orchestration | Not Started |
| 6 | Agent Collaboration | Cooperation, task sharing and collaborative execution | Not Started |
| 7 | Agent Communication | Message passing, communication protocols and coordination | Not Started |
| 8 | Agent Delegation | Task assignment, delegation and ownership | Not Started |
| 9 | Shared State | Shared context, state synchronization and consistency | Not Started |
| 10 | Parallel Agents | Concurrent execution and result aggregation | Not Started |
| 11 | Handoff Patterns | Agent handoffs, routing and control transfer | Not Started |
| 12 | Multi-Agent Memory | Shared and independent memory strategies | Not Started |
| 13 | Multi-Agent Failure Handling | Agent failures, retries, recovery and coordination issues | Not Started |
| 14 | Multi-Agent Optimization | Communication overhead, latency, cost and scalability | Not Started |

### Practical Implementation

- Build a supervisor-based multi-agent system.
- Implement specialized collaborating agents.
- Build a parallel research workflow.
- Implement agent delegation and shared state.

**Directory:** `agentic-ai/multi-agent-systems/`

## Phase 9: Production-Ready Agents

**Objective:** Make agents reliable, secure, observable, and suitable for real-world applications.

### Topics

| # | Topic | Subtopics | Status |
|---:|---|---|---|
| 1 | Middleware Architecture | Middleware concepts, execution hooks and customization | Not Started |
| 2 | Dynamic Agents | Runtime configuration, dynamic instructions and tool selection | Not Started |
| 3 | Long-Term Memory | Persistent memory, retrieval and memory management | Not Started |
| 4 | Long Conversations | Context management, summarization and conversation compaction | Not Started |
| 5 | Human-in-the-Loop | Human approval, rejection, feedback and intervention | Not Started |
| 6 | Guardrails | Input validation, output validation and safety boundaries | Not Started |
| 7 | Prompt Injection Protection | Direct and indirect prompt injection and mitigation strategies | Not Started |
| 8 | Tool Permission Management | Authentication, authorization and least-privilege execution | Not Started |
| 9 | Rate Limiting | Request limits, concurrency controls and resource management | Not Started |
| 10 | Retry Mechanisms | Retry policies, backoff strategies and failure recovery | Not Started |
| 11 | Error Handling | Exception management, fallbacks and graceful degradation | Not Started |
| 12 | Logging and Tracing | Execution traces, structured logs and observability | Not Started |
| 13 | Agent Evaluation | Task success, tool accuracy, trajectory and workflow evaluation | Not Started |
| 14 | Performance Optimization | Latency, throughput, token consumption and resource usage | Not Started |
| 15 | Cost Optimization | Model selection, token management and execution optimization | Not Started |
| 16 | Production Architecture | Application architecture, reliability and scalability | Not Started |
| 17 | API Integration | Exposing agents through FastAPI and REST APIs | Not Started |
| 18 | Testing | Unit, integration, workflow and end-to-end testing | Not Started |
| 19 | Production Deployment | Docker, environment configuration and deployment strategies | Not Started |
| 20 | Production Monitoring | Logs, metrics, traces, alerts and operational monitoring | Not Started |

**Directories:**
- `agentic-ai/guardrails/`
- `agentic-ai/human-in-the-loop/`
- `agentic-ai/evaluation/`
- `agentic-ai/agent-evaluation/`

---

# LangChain Academy Integration

LangChain Academy will be used as a practical learning resource alongside this roadmap.

| Academy Module | Integrated Roadmap | Academy Project |
|---|---|---|
| Module 1: Create Agent | Phases 4 and 5 | Personal Chef |
| Module 2: Advanced Agent | Phases 6, 7 and 8 | Wedding Planner |
| Module 3: Production-Ready Agent | Phase 9 | Email Assistant |

Academy content supplements this roadmap. It does not replace the underlying conceptual learning, independent implementations, or engineering exercises.

## Academy Learning Approach

1. Learn the underlying concept through this roadmap.
2. Study the corresponding Academy lesson.
3. Implement the concept using the Academy repository.
4. Reimplement important concepts independently.
5. Complete additional engineering exercises.
6. Document your implementation and understanding.

---

# Technology Stack

| Category | Technologies |
|---|---|
| Programming | Python |
| LLM Runtime | Ollama |
| Local Models | Qwen, Llama, Gemma |
| LLM Framework | LangChain |
| Agent Orchestration | LangGraph |
| Agent Communication | MCP |
| MCP Development | MCP Python SDK, FastMCP |
| Embeddings | Sentence Transformers, Ollama embeddings |
| Vector Databases | ChromaDB, FAISS, Qdrant |
| RAG Evaluation | RAGAS |
| Agent Evaluation | LangSmith, custom evaluation |
| Observability | LangSmith, OpenTelemetry |
| Backend | FastAPI |
| Frontend | React, TypeScript |
| Testing | Pytest |
| Containerization | Docker |
| Version Control | Git and GitHub |

## Local-First Development Strategy

The primary learning environment will use locally hosted LLMs through Ollama.

Objectives:

- Avoid dependency on paid model APIs during initial learning.
- Experiment with open-weight models.
- Understand local inference and model limitations.
- Build RAG applications and agents using local models.
- Develop MCP servers and clients locally.
- Experiment with different models and their capabilities.
- Introduce hosted model APIs later for comparison and production-oriented experiments.

---

# Portfolio Projects

The following projects will demonstrate practical RAG and Agentic AI engineering skills.

| # | Project | Key Concepts | Status |
|---:|---|---|---|
| 1 | Document Q&A System | Basic RAG, document ingestion and semantic search | Not Started |
| 2 | Enterprise Knowledge Assistant | Advanced RAG, hybrid search and reranking | Not Started |
| 3 | Intelligent Research Assistant | Tool Calling, RAG and agent orchestration | Not Started |
| 4 | MCP-Based Personal Assistant | MCP servers, clients and tool integration | Not Started |
| 5 | Multi-Agent Research Platform | LangGraph and multi-agent collaboration | Not Started |
| 6 | Production AI Assistant | LangGraph, MCP, guardrails and evaluation | Not Started |

All projects should progressively incorporate:

- Clean architecture
- SOLID principles
- Low-Level Design (LLD)
- High-Level Design (HLD)
- API design
- Error handling
- Security
- Testing
- Observability
- Docker-based deployment

---

# Learning Guidelines

1. Understand concepts before adopting frameworks.
2. Implement fundamental components independently wherever practical.
3. Use LangChain and LangGraph after understanding their underlying concepts.
4. Understand retrieval fundamentals before implementing advanced RAG.
5. Understand agent architecture before implementing autonomous agents.
6. Prefer local LLMs during learning and experimentation.
7. Maintain practical Python implementations for each major topic.
8. Document architectural decisions and engineering trade-offs.
9. Build projects incrementally rather than copying complete implementations.
10. Complete exercises and demonstrate understanding before moving to the next phase.

## Completion Criteria

A phase is considered complete when:

- The concepts are understood.
- Practical exercises are implemented.
- Code is documented and organized.
- Important design decisions are understood.
- Knowledge can be explained without depending on framework terminology.
- Relevant tests pass.

### Status Definitions

- **Not Started** — Not yet taught.
- **In Progress** — Currently being learned or practised.
- **Needs Revision** — Previously taught but understanding needs reinforcement.
- **Completed** — Understanding has been demonstrated and completion criteria met.

---

# Progress

- Overall Status: Not Started

### RAG Engineering

- Phase 1: RAG Fundamentals — Not Started
- Phase 2: Advanced RAG — Not Started
- Phase 3: RAG Evaluation and Observability — Not Started

### Agentic AI Engineering

- Phase 4: Agentic AI Fundamentals — Not Started
- Phase 5: LangChain and Agent Development — Not Started
- Phase 6: LangGraph and Agent Orchestration — Not Started
- Phase 7: Model Context Protocol — Not Started
- Phase 8: Multi-Agent Systems — Not Started
- Phase 9: Production-Ready Agents — Not Started

---

**End Goal:** Become capable of designing, developing, evaluating, and deploying production-grade RAG applications, AI agents, MCP integrations, and multi-agent systems as an AI Engineer.
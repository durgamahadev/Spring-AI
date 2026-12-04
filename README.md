# 🚀 Spring AI Projects

> A collection of hands-on **Spring AI** projects exploring Retrieval-Augmented Generation (RAG), vector stores, embeddings and LLM integrations.

![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F?logo=springboot&logoColor=white)
![Spring AI](https://img.shields.io/badge/Spring%20AI-6DB33F?logo=spring&logoColor=white)

Each folder in this repository is a **standalone project** with its own `README.md`, setup instructions and dependencies. Use the table below to jump to the one you need.

---

## 📑 Table of Contents

| # | Project | What it contains | Key tech |
|---|---------|------------------|----------|
| 1 | [**RAG-naive-1**](./RAG-naive-1) | A Naive RAG application that ingests **HR documents** into a vector store, enriches them with generated metadata, and answers questions grounded in those documents. | Chroma, Ollama (`qwen3-embedding:0.6b`, `qwen3:4b`), Gemini |
| 2 | *Coming soon* | *Next project goes here* | |

> 👉 Click a project name to open its folder and read its own README.

---

## 📦 Projects in Detail

### 1. [RAG-naive-1](./RAG-naive-1)

A basic end-to-end **Naive RAG** pipeline built with Spring AI.

- Loads and splits HR documents
- Enriches chunks with metadata using a local LLM
- Embeds and stores them in a **Chroma** vector store
- Retrieves relevant chunks and generates answers with **Gemini**

📖 [Open the README](./RAG-naive-1/README.md)

---

## 🧰 Common Prerequisites

Most projects in this repo need:

- **Java 25**
- **Maven** or **Gradle** (see each project's README)
- **Docker** (for Chroma, Ollama and other services)

Project-specific requirements, commands and configuration are documented inside each project's own README.

---

```
.
├── RAG-naive-1/        # Naive RAG with Chroma + Ollama + Gemini
│   └── README.md
├── <next-project>/   # Upcoming project
└── README.md         # You are here
```

---

## ➕ Adding a New Project

1. Create a new folder at the repo root
2. Add a `README.md` inside it
3. Add a new row to the **Table of Contents** above

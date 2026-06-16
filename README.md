# RAG LangChain4j Demo

This is a small Java Maven demo that uses LangChain4j, Ollama, and PDFBox to answer questions from a local PDF resume.

The app:

- Loads a PDF from the `docs` folder
- Extracts text with Apache PDFBox
- Splits the document into chunks
- Creates embeddings with Ollama's `nomic-embed-text` model
- Stores embeddings in an in-memory embedding store
- Retrieves relevant chunks for a question
- Uses Ollama `llama3` to generate the answer

## Requirements

- Java 8 or newer
- Maven
- Ollama running locally at `http://localhost:11434`
- Ollama models:
  - `llama3`
  - `nomic-embed-text`

Install the models with:

```powershell
ollama pull llama3
ollama pull nomic-embed-text
```

If the `ollama` command is not available in your terminal, make sure Ollama is installed and added to your PATH. You can also verify the local Ollama server with:

```powershell
Invoke-RestMethod http://localhost:11434/api/tags
```

## Project Structure

```text
docs/
  Raghvendra_Dixit_Staff_Tech_Lead_Resume.pdf
src/main/java/com/example/rag/
  App.java
  Assistant.java
  PDFLoader.java
pom.xml
```

## Run

From the project root:

```powershell
mvn clean compile
mvn exec:java "-Dexec.mainClass=com.example.rag.App"
```

The first run can be slow because Ollama may need to load the model into memory. On slower machines, a simple `llama3` response can take close to a minute during model warm-up.

## Current Question

The demo currently asks:

```java
assistant.chat("Who is Raghvendra Dixit?");
```

You can change this question in `App.java`.

## Notes

- The embedding store is in-memory, so embeddings are recreated every time the app starts.
- The PDF path is currently hardcoded in `App.java`.
- Request timeouts are set to two minutes for both the embedding and chat models.

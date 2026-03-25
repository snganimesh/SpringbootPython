from fastapi import FastAPI
import chromadb
from chromadb.utils import embedding_functions

app = FastAPI()

embedding_function = embedding_functions.SentenceTransformerEmbeddingFunction(
    model_name="all-MiniLM-L6-v2"
)

client = chromadb.Client()
collection = client.get_or_create_collection(
    name="knowledge_base",
    embedding_function=embedding_function
)

@app.post("/query")
def query_ai(query: str):
    results = collection.query(
        query_texts=[query],
        n_results=2
    )
    return {"results": results["documents"]}

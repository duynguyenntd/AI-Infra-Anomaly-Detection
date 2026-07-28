from fastapi import FastAPI

app = FastAPI(title="AI Anomaly Detection Service")

@app.get("/")
def read_root():
    return {"status": "ok", "message": "AI Service is running"}

@app.get("/health")
def health_check():
    return {"status": "healthy"}
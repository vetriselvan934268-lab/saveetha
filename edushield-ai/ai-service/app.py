from fastapi import FastAPI
from pydantic import BaseModel, Field

app = FastAPI(title="EduShield AI Risk Service")

class RiskInput(BaseModel):
    attendance: float = Field(ge=0, le=100)
    internal_marks: float = Field(ge=0, le=100)
    assignment_completion: float = Field(ge=0, le=100)
    study_habit_score: float = Field(ge=1, le=10)

@app.get("/health")
def health():
    return {"status": "running"}

@app.post("/predict")
def predict(data: RiskInput):
    # Transparent demonstration formula; replace with a fitted scikit-learn model after collecting approved training data.
    score = (
        data.attendance * 0.30
        + data.internal_marks * 0.35
        + data.assignment_completion * 0.20
        + data.study_habit_score * 10 * 0.15
    )
    if score >= 75:
        risk, level = "LOW", 1
    elif score >= 55:
        risk, level = "MEDIUM", 2
    else:
        risk, level = "HIGH", 3
    weakest = max([
        ("Attendance", 100-data.attendance),
        ("Internal Marks", 100-data.internal_marks),
        ("Assignment Completion", 100-data.assignment_completion),
        ("Study Habit", (10-data.study_habit_score)*10),
    ], key=lambda item: item[1])[0]
    return {
        "riskLevel": risk,
        "score": round(score, 1),
        "keyFactors": [weakest],
        "modelType": "demonstration weighted model",
        "limitations": "Not trained on historical student outcomes; use only to demonstrate the workflow"
    }

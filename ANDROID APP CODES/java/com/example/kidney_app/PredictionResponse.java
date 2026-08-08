package com.example.kidney_app;

public class PredictionResponse {
    private String cnn_prediction;
    private float cnn_confidence;
    private String svm_prediction;
    private float svm_confidence;
    private String suggestion;

    public String getCnnPrediction() { return cnn_prediction; }
    public float getCnnConfidence() { return cnn_confidence; }
    public String getSvmPrediction() { return svm_prediction; }
    public float getSvmConfidence() { return svm_confidence; }
    public String getSuggestion() { return suggestion; }
}

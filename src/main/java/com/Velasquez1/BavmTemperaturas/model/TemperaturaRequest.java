package com.Velasquez1.BavmTemperaturas.model;

public class TemperaturaRequest {
    private double celsius;

    public TemperaturaRequest() {}
    public TemperaturaRequest(double celsius) { this.celsius = celsius; }

    public double getCelsius() { return celsius; }
    public void setCelsius(double celsius) { this.celsius = celsius; }
}

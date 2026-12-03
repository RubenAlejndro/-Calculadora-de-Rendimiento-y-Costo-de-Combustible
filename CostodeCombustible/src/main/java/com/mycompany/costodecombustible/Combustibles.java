package com.mycompany.costodecombustible;


public class Combustibles {

    private double distancia;
    private double rendimiento;
    private double precioCombustible;
    private double porcentajeGanancia;
    private double total;

    public Combustibles() {
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setRendimiento(double rendimiento) {
        this.rendimiento = rendimiento;
    }

    public double getRendimiento() {
        return rendimiento;
    }

    public void setPrecioCombustible(double precioCombustible) {
        this.precioCombustible = precioCombustible;
    }

    public double getPrecioCombustible() {
        return precioCombustible;
    }

    public void setPorcentajeGanancia(double porcentajeGanancia) {
        this.porcentajeGanancia = porcentajeGanancia;
    }

    public double getPorcentajeGanancia() {
        return porcentajeGanancia;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getTotal() {
        return total;
    }
}
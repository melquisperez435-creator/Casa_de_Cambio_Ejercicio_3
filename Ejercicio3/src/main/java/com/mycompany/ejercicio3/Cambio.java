
package com.mycompany.ejercicio3;

public class Cambio {

    private double dolares;
    private double tasaHNL;
    private double tasaEUR;

    public Cambio(double dolares, double tasaHNL, double tasaEUR) {
        this.dolares = dolares;
        this.tasaHNL = tasaHNL;
        this.tasaEUR = tasaEUR;
    }

    public boolean validar() {

        return dolares >= 0
                && tasaHNL > 0
                && tasaEUR > 0
                && Double.isFinite(dolares)
                && Double.isFinite(tasaHNL)
                && Double.isFinite(tasaEUR);
    }

    public double convertirDolares() {
        return dolares;
    }

    public double convertirLempiras() {
        return dolares * tasaHNL;
    }

    public double convertirEuros() {
        return dolares * tasaEUR;
    }
}

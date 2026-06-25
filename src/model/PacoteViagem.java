package model;

public class PacoteViagem {

    private String destino;
    private double valor;

    public PacoteViagem(String destino, double valor) {
        this.destino = destino;
        this.valor = valor;
    }

    public String getDestino() {
        return destino;
    }

    public double getValor() {
        return valor;
    }
}

package model;

public class Venda {

    private cliente cliente;
    private PacoteViagem pacote;

    public Venda(cliente cliente, PacoteViagem pacote) {

        this.cliente = cliente;
        this.pacote = pacote;
    }

    public cliente getCliente() {

        return cliente;
    }

    public PacoteViagem getPacote() {

        return pacote;
    }

    public Object getcliente() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

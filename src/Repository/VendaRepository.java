package repository;

import java.util.ArrayList;
import model.Venda;

public class VendaRepository {

    private ArrayList<Venda> vendas = new ArrayList<>();

    public void salvar(Venda venda) {
        vendas.add(venda);
    }

    public ArrayList<Venda> listar() {
        return vendas;
    }
}

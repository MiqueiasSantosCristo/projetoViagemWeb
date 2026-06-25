package Service;

import model.Venda;
import repository.VendaRepository;
import Util.Validador;

public class VendaService {

    private final VendaRepository repository;

    public VendaService(VendaRepository repository) {
        this.repository = repository;
    }

    public void realizarVenda(Venda venda) {

        if (!Validador.validarCPF(venda.getCliente().getCpf())) {

            System.out.println("CPF inválido!");
            return;
        }

        repository.salvar(venda);

        System.out.println("Venda realizada com sucesso!");
    }

    public void listarVendas() {

        for (Venda venda : repository.listar()) {

            System.out.println("Cliente: "
                    + venda.getCliente().getNome());

            System.out.println("Destino: "
                    + venda.getPacote().getDestino());

            System.out.println("Valor: R$ "
                    + venda.getPacote().getValor());

            System.out.println("---------------------");
        }
    }
}

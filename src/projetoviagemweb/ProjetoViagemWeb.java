package projetoviagemweb;
import Service.VendaService;
import model.cliente;
import model.PacoteViagem;
import model.Venda;
import repository.VendaRepository;
public class ProjetoViagemWeb {

  public static void main(String[] args) {

        cliente cliente =
                new cliente("Isaac", "12345678901");

        PacoteViagem pacote =
                new PacoteViagem("Rio de Janeiro", 2500);

        Venda venda =
                new Venda(cliente, pacote);

        VendaRepository repository =
                new VendaRepository();

        VendaService service =
                new VendaService(repository);

        service.realizarVenda(venda);

        service.listarVendas();
    }
}
    


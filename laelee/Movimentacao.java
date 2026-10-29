
import java.time.LocalDate;

public class Movimentacao {

    Produto produto;
    String tipo;
    int quantidade;
    LocalDate data;

    public Movimentacao(Produto produto, String tipo, int quantidade) {

        this.produto = produto;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.data = LocalDate.now();
    }
}

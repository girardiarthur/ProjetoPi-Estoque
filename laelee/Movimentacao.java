
public class Movimentacao {

    String nomeProduto;  // guarda o nome do produto
    String tipo;         // entrada ou saída
    int quantidade;      // quantas unidades entraram ou saíram

    public Movimentacao(String nomeProduto, String tipo, int quantidade) {
        this.nomeProduto = nomeProduto;
        this.tipo = tipo;
        this.quantidade = quantidade;
    }
}

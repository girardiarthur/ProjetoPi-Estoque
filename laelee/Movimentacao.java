/*
 * CLASSE MOVIMENTACAO
 *
 * Registra uma entrada ou saída de estoque (uma linha do histórico).
 */
public class Movimentacao {

    String nomeProduto;  // guardamos só o nome, assim o histórico não depende do produto existir
    String tipo;         // "Entrada" ou "Saída"
    int quantidade;      // quantas unidades entraram/saíram

    public Movimentacao(String nomeProduto, String tipo, int quantidade) {
        this.nomeProduto = nomeProduto;
        this.tipo = tipo;
        this.quantidade = quantidade;
    }
}

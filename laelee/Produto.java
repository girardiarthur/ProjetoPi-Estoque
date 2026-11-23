/*
 * CLASSE PRODUTO
 *
 * Representa um produto do estoque.
 * Cada objeto Produto guarda suas próprias informações.
 */
public class Produto {

    String nome;            // nome do produto
    String categoria;       // SSD, HD, processador...
    int quantidade;         // unidades em estoque
    double preco;           // valor de aquisição de UMA unidade (não é o preço de venda)
    Tributacao tributacao;  // NCM e alíquotas de impostos da categoria

    // CONSTRUTOR: roda quando usamos "new Produto(...)".
    // O "this" diferencia o atributo da classe do parâmetro de mesmo nome.
    public Produto(String nome, String categoria, int quantidade, double preco, Tributacao tributacao) {
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.preco = preco;
        this.tributacao = tributacao;
    }
}

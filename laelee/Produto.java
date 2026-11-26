// guarda as informações de um produto
public class Produto {

    String nome;            // nome do produto
    String categoria;       // tipo de hardware
    int quantidade;         // unidades em estoque
    double preco;           // preço bruto
    Tributacao tributacao;  // impostos

    // O this diferencia o atributo da classe do parâmetro de mesmo nome.
    public Produto(String nome, String categoria, int quantidade, double preco, Tributacao tributacao) {
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.preco = preco;
        this.tributacao = tributacao;
    }
}

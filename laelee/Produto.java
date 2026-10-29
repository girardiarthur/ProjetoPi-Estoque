
/*
 * CLASSE PRODUTO
 *
 * Representa um produto que pode ser cadastrado no sistema.
 *
 * Cada objeto Produto possui suas próprias informações,
 * como nome, categoria, quantidade, preço e tributação.
 */
public class Produto {

    /*
     * ATRIBUTOS DA CLASSE
     *
     * São as características que cada produto terá.
     */

    // Nome utilizado para identificar o produto.
    String nome;

    // Categoria do produto, como SSD, HD ou processador.
    String categoria;

    // Quantidade de unidades disponíveis no estoque.
    int quantidade;

    /*
     * Valor de aquisição de UMA unidade do produto.
     *
     * Não representa o preço de venda.
     * O preço de venda é calculado posteriormente,
     * considerando os impostos e a margem de lucro.
     */
    double preco;

    /*
     * REFERÊNCIA PARA A CLASSE TRIBUTACAO
     *
     * Cada produto possui um objeto Tributacao associado.
     *
     * Esse objeto contém o NCM e as alíquotas de II e IPI
     * correspondentes à categoria do produto.
     */
    Tributacao tributacao;


    /*
     * CONSTRUTOR
     *
     * É executado quando criamos um novo objeto Produto
     * utilizando a palavra-chave new.
     *
     * Recebe os dados necessários para inicializar o produto.
     */
    public Produto(String nome, String categoria, int quantidade, double preco, Tributacao tributacao) {

        /*
         * THIS:
         * Representa o próprio objeto que está sendo criado.
         *
         * É utilizado para diferenciar os atributos da classe
         * dos parâmetros recebidos pelo construtor.
         */

        // Armazena o nome recebido no atributo nome.
        this.nome = nome;

        // Armazena a categoria recebida.
        this.categoria = categoria;

        // Define a quantidade inicial do produto.
        this.quantidade = quantidade;

        // Define o valor de aquisição unitário.
        this.preco = preco;

        // Associa os dados tributários ao produto.
        this.tributacao = tributacao;
    }
}

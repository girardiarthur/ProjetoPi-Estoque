
/*
 * CLASSE TRIBUTACAO
 *
 * Armazena as informações tributárias de um produto,
 * incluindo seu NCM e as alíquotas de II e IPI.
 *
 * Também possui métodos responsáveis pelos cálculos
 * dos impostos, custo total e preço de venda.
 */
public class Tributacao {

    /*
     * ATRIBUTOS DA CLASSE
     */

    // NCM: código utilizado para identificar a classificação fiscal do produto.
    String ncm;

    // Alíquota do Imposto de Importação.
    // Exemplo: 10,8% é representado por 0.108.
    double II;

    // Alíquota do Imposto sobre Produtos Industrializados.
    // Exemplo: 15% é representado por 0.15.
    double IPI;


    /*
     * CONSTRUTOR
     *
     * É executado quando um objeto Tributacao é criado.
     *
     * Recebe o NCM e as alíquotas correspondentes
     * à categoria do produto.
     */
    public Tributacao(String ncm, double II, double IPI) {

        // Armazena o NCM recebido no atributo da classe.
        this.ncm = ncm;

        // Define a alíquota de Imposto de Importação.
        this.II = II;

        // Define a alíquota de IPI.
        this.IPI = IPI;
    }


    /*
     * CALCULAR II
     *
     * Recebe o valor de aquisição do produto e calcula
     * o Imposto de Importação utilizando a alíquota armazenada.
     *
     * RETURN:
     * Devolve o resultado do cálculo para quem chamou o método.
     */
    public double calcularII(double valorProduto) {

        // Multiplica o valor do produto pela alíquota de II.
        return valorProduto * II;
    }


    /*
     * CALCULAR IPI
     *
     * Recebe o valor do produto e calcula o IPI.
     *
     * Neste modelo didático, a base de cálculo considera
     * o valor do produto somado ao Imposto de Importação.
     */
    public double calcularIPI(double valorProduto) {

        /*
         * Chama o próprio método calcularII()
         * para obter o valor do Imposto de Importação.
         */
        double valorII = calcularII(valorProduto);

        /*
         * Soma o valor do produto ao II e multiplica
         * o resultado pela alíquota de IPI.
         */
        return (valorProduto + valorII) * IPI;
    }


    /*
     * CALCULAR CUSTO TOTAL
     *
     * Soma o valor de aquisição do produto aos impostos calculados.
     */
    public double calcularCustoTotal(double valorProduto) {

        // Calcula o Imposto de Importação.
        double valorII = calcularII(valorProduto);

        // Calcula o IPI.
        double valorIPI = calcularIPI(valorProduto);

        // Retorna o valor do produto somado aos dois impostos.
        return valorProduto + valorII + valorIPI;
    }


    /*
     * CALCULAR PREÇO DE VENDA
     *
     * Recebe:
     * custoTotal = custo do produto incluindo os impostos calculados.
     * margemLucro = percentual de margem que será aplicado.
     */
    public double calcularPrecoVenda(double custoTotal, double margemLucro) {

        /*
         * Divide a margem por 100 para transformar
         * o percentual em número decimal.
         *
         * Exemplo:
         * 30 / 100 = 0.30
         *
         * Depois soma 1 para preservar o custo original
         * e acrescentar a margem.
         *
         * Exemplo:
         * 1 + 0.30 = 1.30
         */
        return custoTotal * (1 + margemLucro / 100);
    }
}

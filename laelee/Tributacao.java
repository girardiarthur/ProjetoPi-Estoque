/*
 * CLASSE TRIBUTACAO
 *
 * Guarda o NCM e as alíquotas (II e IPI) de uma categoria
 * e tem os métodos que calculam impostos, custo e preço de venda.
 */
public class Tributacao {

    String ncm;   // código de classificação fiscal
    double ii;    // alíquota do Imposto de Importação (10,8% = 0.108)
    double ipi;   // alíquota do IPI (15% = 0.15)

    public Tributacao(String ncm, double ii, double ipi) {
        this.ncm = ncm;
        this.ii = ii;
        this.ipi = ipi;
    }

    // II = valor do produto x alíquota de II
    public double calcularII(double valorProduto) {
        return valorProduto * ii;
    }

    // IPI = (valor do produto + II) x alíquota de IPI
    public double calcularIPI(double valorProduto) {
        double valorII = calcularII(valorProduto);
        return (valorProduto + valorII) * ipi;
    }

    // Custo total = produto + II + IPI
    public double calcularCustoTotal(double valorProduto) {
        return valorProduto + calcularII(valorProduto) + calcularIPI(valorProduto);
    }

    // Preço de venda = custo total + margem de lucro (em %)
    // Exemplo: margem 30 -> custo x 1,30
    public double calcularPrecoVenda(double custoTotal, double margemLucro) {
        return custoTotal * (1 + margemLucro / 100);
    }
}

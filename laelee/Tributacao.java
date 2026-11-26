// guarda as infos de impostos
public class Tributacao {

    String ncm;
    double ii;
    double ipi;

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

    // Preço de venda = custo total + margem de lucro
    public double calcularPrecoVenda(double custoTotal, double margemLucro) {
        return custoTotal * (1 + margemLucro / 100);
    }
}

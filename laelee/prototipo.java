package laelee;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 * PROTÓTIPO - Sistema de Gerenciamento de Estoque Tributável (loja de hardware)
 * Foco: interface de terminal em ASCII.
 *
 * Tudo em um único arquivo para facilitar. Depois vocês podem separar em
 * classes (Produto, Imposto, Interface...) conforme a divisão do grupo.
 *
 * Como rodar:  javac Main.java   e depois   java Main
 */
public class prototipo {

    // ======================================================================
    // CONFIGURAÇÕES (fácil de mexer)
    // ======================================================================
    static final int LARGURA = 78;                       // largura total das caixas
    static final Locale PT = Locale.forLanguageTag("pt-BR");
    static final String ARQUIVO_CSV = "estoque.csv";

    // Tabela de impostos (mesma ordem em todos os vetores) - vem do PDF do projeto
    static final String[] CATEGORIAS = {
            "Placa-mãe", "Memória RAM", "SSD", "HD",
            "Gabinete", "Cooler", "Fonte", "Processador"
    };
    static final String[] NCMS = {
            "8473.30.41", "8473.30.42", "8471.70.40", "8471.70.10",
            "8473.30.11", "8414.59.90", "8504.40.90", "8542.31.10"
    };
    static final double[] ALIQ_II = {
            0.108, 0.108, 0.108, 0.072, 0.108, 0.126, 0.126, 0.0
    };
    static final double[] ALIQ_IPI = {
            0.15, 0.15, 0.0975, 0.0975, 0.065, 0.0, 0.0975, 0.013
    };
    static final double ALIQ_PIS_COFINS = 0.0925;        // 9,25%
    static final double ALIQ_ICMS = 0.18;                // 18%

    // ======================================================================
    // DADOS (por enquanto em memória; depois vira banco de dados)
    // ======================================================================
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Produto> produtos = new ArrayList<>();
    static ArrayList<String> historico = new ArrayList<>();
    static int proximoId = 1;

    // ======================================================================
    // CLASSE PRODUTO (com o cálculo de impostos)
    // ======================================================================
    static class Produto {
        int id;
        String nome;
        int categoria;      // posição nos vetores CATEGORIAS / ALIQ_II / ALIQ_IPI
        double custo;       // valor base unitário (sem impostos)
        int quantidade;
        int minimo;         // abaixo (ou igual) a isso, gera alerta

        Produto(int id, String nome, int categoria, double custo, int quantidade, int minimo) {
            this.id = id;
            this.nome = nome;
            this.categoria = categoria;
            this.custo = custo;
            this.quantidade = quantidade;
            this.minimo = minimo;
        }

        // SIMPLIFICAÇÃO DO PROTÓTIPO: PIS/COFINS e ICMS calculados sobre (custo + II + IPI).
        // Ajustem conforme a regra de negócio definida pelo grupo.
        double valorII()        { return custo * ALIQ_II[categoria]; }
        double valorIPI()       { return (custo + valorII()) * ALIQ_IPI[categoria]; }
        double baseConsumo()    { return custo + valorII() + valorIPI(); }
        double valorPisCofins() { return baseConsumo() * ALIQ_PIS_COFINS; }
        double valorIcms()      { return baseConsumo() * ALIQ_ICMS; }
        double totalImpostos()  { return valorII() + valorIPI() + valorPisCofins() + valorIcms(); }
        double precoFinal()     { return custo + totalImpostos(); }

        boolean estoqueBaixo()  { return quantidade <= minimo; }
    }

    // ======================================================================
    // MAIN
    // ======================================================================
    public static void main(String[] args) {
        carregarExemplos();

        boolean rodando = true;
        while (rodando) {
            telaMenu();
            int opcao = lerInt("Escolha uma opção: ");

            switch (opcao) {
                case 1: telaDashboard(); break;
                case 2: telaListar(); break;
                case 3: telaCadastrar(); break;
                case 4: telaBuscar(); break;
                case 5: telaAlterar(); break;
                case 6: telaExcluir(); break;
                case 7: telaMovimentar(); break;
                case 8: telaAlertas(); break;
                case 9: telaExportar(); break;
                case 0: rodando = false; break;
                default:
                    mensagem("ERRO", "Opção inválida. Escolha um número do menu.");
                    pausa();
            }
        }

        limpar();
        System.out.println(linha('='));
        System.out.println(centro("Obrigado por usar o sistema. Até logo!"));
        System.out.println(linha('='));
    }

    // ======================================================================
    // TELAS
    // ======================================================================

    static void telaMenu() {
        cabecalho("Início");
        int alertas = contarAlertas();

        System.out.println(linha('-'));
        System.out.println(linhaTexto(""));
        System.out.println(linhaTexto("  [1] Dashboard"));
        System.out.println(linhaTexto("  [2] Listar produtos"));
        System.out.println(linhaTexto("  [3] Cadastrar produto"));
        System.out.println(linhaTexto("  [4] Buscar produto"));
        System.out.println(linhaTexto("  [5] Alterar produto"));
        System.out.println(linhaTexto("  [6] Excluir produto"));
        System.out.println(linhaTexto("  [7] Movimentar estoque (entrada / saída)"));
        if (alertas > 0) {
            System.out.println(linhaTexto("  [8] Alertas de estoque   <<< " + alertas + " produto(s) em alerta! >>>"));
        } else {
            System.out.println(linhaTexto("  [8] Alertas de estoque"));
        }
        System.out.println(linhaTexto("  [9] Exportar CSV"));
        System.out.println(linhaTexto(""));
        System.out.println(linhaTexto("  [0] Sair"));
        System.out.println(linhaTexto(""));
        System.out.println(linha('-'));
    }

    static void telaDashboard() {
        cabecalho("Início > Dashboard");

        int totalUnidades = 0;
        int maiorQtd = 0;
        double valorCusto = 0;
        double valorImpostos = 0;
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            totalUnidades += p.quantidade;
            valorCusto += p.custo * p.quantidade;
            valorImpostos += p.totalImpostos() * p.quantidade;
            if (p.quantidade > maiorQtd) {
                maiorQtd = p.quantidade;
            }
        }
        double valorTotal = valorCusto + valorImpostos;

        // --- Resumo ---
        System.out.println(linha('-'));
        System.out.println(linhaTexto("RESUMO DO ESTOQUE"));
        System.out.println(linha('-'));
        System.out.println(linhaValor("Produtos cadastrados", String.valueOf(produtos.size())));
        System.out.println(linhaValor("Unidades em estoque", String.valueOf(totalUnidades)));
        System.out.println(linhaValor("Valor de custo (sem impostos)", moeda(valorCusto)));
        System.out.println(linhaValor("Total de impostos", moeda(valorImpostos)));
        System.out.println(linhaValor("Valor total com impostos", moeda(valorTotal)));
        System.out.println(linhaValor("Produtos em alerta", String.valueOf(contarAlertas())));

        // --- Composição do valor ---
        System.out.println(linha('-'));
        System.out.println(linhaTexto("COMPOSIÇÃO DO VALOR  (# custo   = impostos)"));
        System.out.println(linha('-'));
        double percImpostos = valorTotal > 0 ? (valorImpostos / valorTotal) * 100 : 0;
        System.out.println(linhaTexto(barra(valorCusto, valorTotal, 40, '#', '=')
                + "  impostos: " + String.format(PT, "%.1f%%", percImpostos)));

        // --- Barras por produto ---
        System.out.println(linha('-'));
        System.out.println(linhaTexto("NÍVEL DE ESTOQUE POR PRODUTO"));
        System.out.println(linha('-'));
        if (produtos.isEmpty()) {
            System.out.println(linhaTexto("Nenhum produto cadastrado."));
        }
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            String aviso = p.estoqueBaixo() ? " <-- BAIXO" : "";
            String texto = String.format("%-16s %s %4d un%s",
                    cortar(p.nome, 16),
                    barra(p.quantidade, maiorQtd, 28, '#', '.'),
                    p.quantidade, aviso);
            System.out.println(linhaTexto(texto));
        }

        // --- Últimas movimentações ---
        System.out.println(linha('-'));
        System.out.println(linhaTexto("ÚLTIMAS MOVIMENTAÇÕES"));
        System.out.println(linha('-'));
        if (historico.isEmpty()) {
            System.out.println(linhaTexto("Nenhuma movimentação registrada."));
        }
        int inicio = Math.max(0, historico.size() - 5);
        for (int i = historico.size() - 1; i >= inicio; i--) {
            System.out.println(linhaTexto(historico.get(i)));
        }
        System.out.println(linha('-'));
        pausa();
    }

    static void telaListar() {
        cabecalho("Início > Produtos");
        tabela(produtos);
        pausa();
    }

    static void telaCadastrar() {
        cabecalho("Início > Cadastrar produto");
        mostrarCategorias();

        int cat = lerInt("Categoria (1-" + CATEGORIAS.length + "): ") - 1;
        if (cat < 0 || cat >= CATEGORIAS.length) {
            mensagem("ERRO", "Categoria inválida.");
            pausa();
            return;
        }

        String nome = lerTexto("Nome do produto: ");
        if (nome.isEmpty()) {
            mensagem("ERRO", "O nome não pode ficar vazio.");
            pausa();
            return;
        }
        double custo = lerDouble("Valor base unitário (R$): ");
        int qtd = lerInt("Quantidade inicial: ");
        int min = lerInt("Estoque mínimo (para alerta): ");

        if (custo <= 0 || qtd < 0 || min < 0) {
            mensagem("ERRO", "Valores inválidos. Use valor > 0 e quantidades >= 0.");
            pausa();
            return;
        }

        Produto novo = new Produto(proximoId, nome, cat, custo, qtd, min);

        System.out.println();
        cartaoProduto(novo);

        if (lerSimNao("Confirmar cadastro? (s/n): ")) {
            produtos.add(novo);
            proximoId++;
            historico.add("CADASTRO   " + cortar(nome, 30) + " (" + qtd + " un)");
            mensagem("OK", "Produto cadastrado com sucesso! ID " + novo.id);
        } else {
            mensagem("!", "Cadastro cancelado.");
        }
        pausa();
    }

    static void telaBuscar() {
        cabecalho("Início > Buscar produto");
        String termo = lerTexto("Digite parte do nome (ou da categoria): ").toLowerCase();

        ArrayList<Produto> achados = new ArrayList<>();
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            if (p.nome.toLowerCase().contains(termo)
                    || CATEGORIAS[p.categoria].toLowerCase().contains(termo)) {
                achados.add(p);
            }
        }

        System.out.println();
        if (achados.isEmpty()) {
            mensagem("!", "Nenhum produto encontrado.");
            pausa();
            return;
        }
        tabela(achados);

        int id = lerInt("Digite o ID para ver os detalhes (0 = voltar): ");
        if (id != 0) {
            Produto p = buscarPorId(id);
            if (p == null) {
                mensagem("ERRO", "ID não encontrado.");
            } else {
                System.out.println();
                cartaoProduto(p);
            }
            pausa();
        }
    }

    static void telaAlterar() {
        cabecalho("Início > Alterar produto");
        tabela(produtos);

        int id = lerInt("ID do produto a alterar (0 = voltar): ");
        if (id == 0) {
            return;
        }
        Produto p = buscarPorId(id);
        if (p == null) {
            mensagem("ERRO", "ID não encontrado.");
            pausa();
            return;
        }

        System.out.println();
        System.out.println("Pressione ENTER para manter o valor atual.");
        System.out.println();

        String nome = lerTexto("Nome [" + p.nome + "]: ");
        if (!nome.isEmpty()) {
            p.nome = nome;
        }

        String custoTxt = lerTexto("Valor base [" + num(p.custo) + "]: ");
        if (!custoTxt.isEmpty()) {
            try {
                double novo = Double.parseDouble(custoTxt.replace(".", "").replace(",", "."));
                if (novo > 0) {
                    p.custo = novo;
                } else {
                    mensagem("!", "Valor ignorado (precisa ser maior que 0).");
                }
            } catch (NumberFormatException e) {
                mensagem("!", "Valor ignorado (número inválido).");
            }
        }

        String minTxt = lerTexto("Estoque mínimo [" + p.minimo + "]: ");
        if (!minTxt.isEmpty()) {
            try {
                int novo = Integer.parseInt(minTxt);
                if (novo >= 0) {
                    p.minimo = novo;
                }
            } catch (NumberFormatException e) {
                mensagem("!", "Mínimo ignorado (número inválido).");
            }
        }

        System.out.println();
        cartaoProduto(p);
        mensagem("OK", "Produto alterado.");
        pausa();
    }

    static void telaExcluir() {
        cabecalho("Início > Excluir produto");
        tabela(produtos);

        int id = lerInt("ID do produto a excluir (0 = voltar): ");
        if (id == 0) {
            return;
        }
        Produto p = buscarPorId(id);
        if (p == null) {
            mensagem("ERRO", "ID não encontrado.");
            pausa();
            return;
        }

        System.out.println();
        cartaoProduto(p);
        if (lerSimNao("Tem certeza que deseja EXCLUIR? (s/n): ")) {
            produtos.remove(p);
            historico.add("EXCLUSÃO   " + cortar(p.nome, 30));
            mensagem("OK", "Produto excluído.");
        } else {
            mensagem("!", "Exclusão cancelada.");
        }
        pausa();
    }

    static void telaMovimentar() {
        cabecalho("Início > Movimentar estoque");
        tabela(produtos);

        int id = lerInt("ID do produto (0 = voltar): ");
        if (id == 0) {
            return;
        }
        Produto p = buscarPorId(id);
        if (p == null) {
            mensagem("ERRO", "ID não encontrado.");
            pausa();
            return;
        }

        System.out.println();
        System.out.println(linha('-'));
        System.out.println(linhaTexto("Produto: " + p.nome));
        System.out.println(linhaTexto("Em estoque: " + p.quantidade + " un   |   Mínimo: " + p.minimo + " un"));
        System.out.println(linha('-'));
        System.out.println("  [1] Entrada (compra / reposição)");
        System.out.println("  [2] Saída (venda)");
        System.out.println();

        int tipo = lerInt("Tipo de movimentação: ");
        if (tipo != 1 && tipo != 2) {
            mensagem("ERRO", "Tipo inválido.");
            pausa();
            return;
        }
        int qtd = lerInt("Quantidade: ");
        if (qtd <= 0) {
            mensagem("ERRO", "A quantidade precisa ser maior que 0.");
            pausa();
            return;
        }

        if (tipo == 1) {
            p.quantidade += qtd;
            historico.add("ENTRADA    +" + qtd + " " + cortar(p.nome, 30));
            mensagem("OK", "Entrada registrada. Novo saldo: " + p.quantidade + " un.");
        } else {
            if (qtd > p.quantidade) {
                mensagem("ERRO", "Saldo insuficiente! Disponível: " + p.quantidade + " un.");
                pausa();
                return;
            }
            p.quantidade -= qtd;
            historico.add("SAÍDA      -" + qtd + " " + cortar(p.nome, 30));
            mensagem("OK", "Saída registrada. Novo saldo: " + p.quantidade + " un.");
            if (p.estoqueBaixo()) {
                mensagem("!", "ATENÇÃO: estoque baixo para " + p.nome + "!");
            }
        }
        pausa();
    }

    static void telaAlertas() {
        cabecalho("Início > Alertas de estoque");

        int encontrados = 0;
        System.out.println(linha('-'));
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            if (p.estoqueBaixo()) {
                encontrados++;
                String situacao = p.quantidade == 0 ? "ZERADO" : "BAIXO";
                int sugestao = (p.minimo * 2) - p.quantidade;
                System.out.println(linhaTexto("[!] " + situacao + "  -  " + p.nome));
                System.out.println(linhaTexto("    Em estoque: " + p.quantidade + " un   Mínimo: " + p.minimo
                        + " un   Sugestão de compra: " + sugestao + " un"));
                System.out.println(linha('-'));
            }
        }
        if (encontrados == 0) {
            System.out.println(linhaTexto("Nenhum alerta. Todos os produtos estão acima do mínimo."));
            System.out.println(linha('-'));
        }
        pausa();
    }

    static void telaExportar() {
        cabecalho("Início > Exportar CSV");

        try (FileWriter fw = new FileWriter(ARQUIVO_CSV)) {
            fw.write("ID;Nome;Categoria;NCM;Quantidade;Estoque_Minimo;Custo;II;IPI;PIS_COFINS;ICMS;Preco_Final;Valor_Total\n");
            for (int i = 0; i < produtos.size(); i++) {
                Produto p = produtos.get(i);
                fw.write(p.id + ";"
                        + p.nome + ";"
                        + CATEGORIAS[p.categoria] + ";"
                        + NCMS[p.categoria] + ";"
                        + p.quantidade + ";"
                        + p.minimo + ";"
                        + String.format(PT, "%.2f", p.custo) + ";"
                        + String.format(PT, "%.2f", p.valorII()) + ";"
                        + String.format(PT, "%.2f", p.valorIPI()) + ";"
                        + String.format(PT, "%.2f", p.valorPisCofins()) + ";"
                        + String.format(PT, "%.2f", p.valorIcms()) + ";"
                        + String.format(PT, "%.2f", p.precoFinal()) + ";"
                        + String.format(PT, "%.2f", p.precoFinal() * p.quantidade) + "\n");
            }
            mensagem("OK", "Arquivo gerado com " + produtos.size() + " produto(s).");
            System.out.println("  Local: " + new File(ARQUIVO_CSV).getAbsolutePath());
        } catch (IOException e) {
            mensagem("ERRO", "Não foi possível gerar o arquivo: " + e.getMessage());
        }
        pausa();
    }

    // ======================================================================
    // COMPONENTES VISUAIS (a parte mais importante do protótipo)
    // ======================================================================

    /** Limpa o terminal (códigos ANSI). No CMD antigo do Windows pode não funcionar. */
    static void limpar() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    /** Cabeçalho padrão de todas as telas. */
    static void cabecalho(String caminho) {
        limpar();
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(linha('='));
        System.out.println(centro("H A R D S T O C K"));
        System.out.println(centro("Gerenciamento de Estoque Tributável"));
        System.out.println(linha('='));
        System.out.println(linhaValor(caminho, data));
    }

    /** +----------------+  (borda horizontal) */
    static String linha(char c) {
        return "+" + repetir(c, LARGURA - 2) + "+";
    }

    /** |  texto           |  (linha de texto dentro da caixa) */
    static String linhaTexto(String texto) {
        return "| " + direita(texto, LARGURA - 4) + " |";
    }

    /** |  rótulo ............ valor  |  (valor alinhado à direita) */
    static String linhaValor(String rotulo, String valor) {
        int espacos = LARGURA - 4 - rotulo.length() - valor.length();
        if (espacos < 1) {
            espacos = 1;
        }
        return linhaTexto(rotulo + repetir(' ', espacos) + valor);
    }

    /** |        texto centralizado        | */
    static String centro(String texto) {
        int total = LARGURA - 4 - texto.length();
        int esq = total / 2;
        return linhaTexto(repetir(' ', esq) + texto);
    }

    /** Barra de progresso: [#####.....] */
    static String barra(double parte, double total, int tamanho, char cheio, char vazio) {
        int n = 0;
        if (total > 0) {
            n = (int) Math.round((parte / total) * tamanho);
        }
        return "[" + repetir(cheio, n) + repetir(vazio, tamanho - n) + "]";
    }

    /** Mensagens padronizadas: [ OK ], [ ERRO ], [ ! ] */
    static void mensagem(String tipo, String texto) {
        System.out.println();
        System.out.println("  [ " + tipo + " ] " + texto);
    }

    static void pausa() {
        System.out.println();
        System.out.print("  Pressione ENTER para continuar...");
        sc.nextLine();
    }

    /** Tabela de produtos (usada em listar, buscar, alterar, excluir...). */
    static void tabela(ArrayList<Produto> lista) {
        int[] w = {3, 16, 11, 4, 10, 11, 1};   // largura de cada coluna
        String sep = separador(w);

        System.out.println(sep);
        System.out.println(String.format("| %3s | %-16s | %-11s | %4s | %10s | %11s | %s |",
                "ID", "Produto", "Categoria", "Qtd", "Custo(R$)", "Final(R$)", " "));
        System.out.println(sep);

        if (lista.isEmpty()) {
            System.out.println(linhaTexto("Nenhum produto para exibir."));
        }
        for (int i = 0; i < lista.size(); i++) {
            Produto p = lista.get(i);
            String status = " ";
            if (p.quantidade == 0) {
                status = "X";
            } else if (p.estoqueBaixo()) {
                status = "!";
            }
            System.out.println(String.format("| %3d | %-16s | %-11s | %4d | %10s | %11s | %s |",
                    p.id, cortar(p.nome, 16), cortar(CATEGORIAS[p.categoria], 11),
                    p.quantidade, num(p.custo), num(p.precoFinal()), status));
        }
        System.out.println(sep);
        System.out.println(linhaTexto("Legenda:  ! estoque baixo    X estoque zerado"));
        System.out.println(linha('-'));
    }

    /** Monta a linha separadora da tabela a partir das larguras das colunas. */
    static String separador(int[] larguras) {
        String s = "+";
        for (int i = 0; i < larguras.length; i++) {
            s += repetir('-', larguras[i] + 2) + "+";
        }
        return s;
    }

    /** Cartão com todos os dados e o detalhamento dos impostos de um produto. */
    static void cartaoProduto(Produto p) {
        int c = p.categoria;
        System.out.println(linha('-'));
        System.out.println(linhaTexto("PRODUTO: " + p.nome + "   (ID " + p.id + ")"));
        System.out.println(linha('-'));
        System.out.println(linhaValor("Categoria", CATEGORIAS[c]));
        System.out.println(linhaValor("NCM", NCMS[c]));
        System.out.println(linhaValor("Estoque atual / mínimo", p.quantidade + " / " + p.minimo));
        System.out.println(linha('-'));
        System.out.println(linhaTexto("DETALHAMENTO POR UNIDADE"));
        System.out.println(linha('-'));
        System.out.println(linhaValor("Valor base", moeda(p.custo)));
        System.out.println(linhaValor("(+) II      " + pct(ALIQ_II[c]), moeda(p.valorII())));
        System.out.println(linhaValor("(+) IPI     " + pct(ALIQ_IPI[c]), moeda(p.valorIPI())));
        System.out.println(linhaValor("(+) PIS/COFINS " + pct(ALIQ_PIS_COFINS), moeda(p.valorPisCofins())));
        System.out.println(linhaValor("(+) ICMS    " + pct(ALIQ_ICMS), moeda(p.valorIcms())));
        System.out.println(linha('-'));
        System.out.println(linhaValor("Total de impostos", moeda(p.totalImpostos())));
        System.out.println(linhaValor("PREÇO FINAL (unidade)", moeda(p.precoFinal())));
        System.out.println(linhaValor("Valor total em estoque", moeda(p.precoFinal() * p.quantidade)));
        System.out.println(linha('-'));
    }

    static void mostrarCategorias() {
        System.out.println(linha('-'));
        System.out.println(linhaTexto("CATEGORIAS DISPONÍVEIS"));
        System.out.println(linha('-'));
        for (int i = 0; i < CATEGORIAS.length; i++) {
            String texto = String.format("[%d] %-12s NCM %-10s II %7s  IPI %7s",
                    i + 1, CATEGORIAS[i], NCMS[i], pct(ALIQ_II[i]), pct(ALIQ_IPI[i]));
            System.out.println(linhaTexto(texto));
        }
        System.out.println(linha('-'));
    }

    // ======================================================================
    // ENTRADA DE DADOS (leitura segura, não quebra se digitar letra)
    // ======================================================================

    static String lerTexto(String pergunta) {
        System.out.print("  " + pergunta);
        return sc.nextLine().trim();
    }

    static int lerInt(String pergunta) {
        while (true) {
            String txt = lerTexto(pergunta);
            try {
                return Integer.parseInt(txt);
            } catch (NumberFormatException e) {
                System.out.println("  [ ERRO ] Digite um número inteiro válido.");
            }
        }
    }

    static double lerDouble(String pergunta) {
        while (true) {
            String txt = lerTexto(pergunta);
            try {
                // aceita 1.234,56  ou  1234.56  ou  1234,56
                if (txt.contains(",")) {
                    txt = txt.replace(".", "").replace(",", ".");
                }
                return Double.parseDouble(txt);
            } catch (NumberFormatException e) {
                System.out.println("  [ ERRO ] Digite um valor válido (ex: 199,90).");
            }
        }
    }

    static boolean lerSimNao(String pergunta) {
        String r = lerTexto(pergunta).toLowerCase();
        return r.equals("s") || r.equals("sim");
    }

    // ======================================================================
    // FUNÇÕES AUXILIARES
    // ======================================================================

    static Produto buscarPorId(int id) {
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).id == id) {
                return produtos.get(i);
            }
        }
        return null;
    }

    static int contarAlertas() {
        int n = 0;
        for (int i = 0; i < produtos.size(); i++) {
            if (produtos.get(i).estoqueBaixo()) {
                n++;
            }
        }
        return n;
    }

    static String repetir(char c, int vezes) {
        String s = "";
        for (int i = 0; i < vezes; i++) {
            s += c;
        }
        return s;
    }

    /** Corta o texto se passar do tamanho. */
    static String cortar(String t, int max) {
        if (t.length() > max) {
            return t.substring(0, max);
        }
        return t;
    }

    /** Completa com espaços à direita até o tamanho (e corta se passar). */
    static String direita(String t, int tamanho) {
        t = cortar(t, tamanho);
        return t + repetir(' ', tamanho - t.length());
    }

    static String moeda(double v) {
        return "R$ " + num(v);
    }

    static String num(double v) {
        return String.format(PT, "%,.2f", v);
    }

    static String pct(double v) {
        return String.format(PT, "%.2f%%", v * 100);
    }

    /** Alguns produtos de exemplo para já ver a interface "viva". Apague quando ligar ao banco. */
    static void carregarExemplos() {
        produtos.add(new Produto(proximoId++, "Ryzen 5 5600", 7, 750.00, 12, 5));
        produtos.add(new Produto(proximoId++, "B550M Aorus Elite", 0, 680.00, 4, 5));
        produtos.add(new Produto(proximoId++, "DDR4 16GB 3200", 1, 210.00, 25, 10));
        produtos.add(new Produto(proximoId++, "SSD NVMe 1TB", 2, 390.00, 18, 8));
        produtos.add(new Produto(proximoId++, "HD 2TB Barracuda", 3, 420.00, 0, 3));
        produtos.add(new Produto(proximoId++, "Fonte 650W 80Plus", 6, 330.00, 9, 4));
        produtos.add(new Produto(proximoId++, "Cooler Air 120mm", 5, 95.00, 30, 10));
        historico.add("ENTRADA    +10 DDR4 16GB 3200");
        historico.add("SAÍDA      -3 SSD NVMe 1TB");
        historico.add("SAÍDA      -2 HD 2TB Barracuda");
    }
}

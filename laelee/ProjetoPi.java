import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Programa para controlar o estoque de uma loja de hardware.
 * Calcula ii, ipi, custo total e preço de venda de cada produto.
 */
public class ProjetoPi {

    // Listas Arraylist que guardam os dados enquanto o programa roda como se fosse o banco de dados
    static ArrayList<Produto> produtos = new ArrayList<>();
    static ArrayList<Movimentacao> movimentacoes = new ArrayList<>();
    // Scanner único, usado por todos os métodos
    static Scanner entrada = new Scanner(System.in, "UTF-8");

    // lucro de 30 nos produtos
    static double margemLucro = 30;

    // Até essa quantidade o estoque é considerado "baixo"
    static int limiteEstoqueBaixo = 5;


    // Lê um número inteiro. Se digitar letra, avisa e pergunta de novo o try catch segura os erros
    public static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                int numero = entrada.nextInt();
                entrada.nextLine();   // limpa o next int que sobrou no Scanner
                return numero;
            } catch (InputMismatchException e) {
                System.out.println("Digite apenas números inteiros!");
                entrada.nextLine();   // limpa o texto errado
            }
        }
    }

    // Lê um número decimal
    public static double lerDecimal(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                double numero = entrada.nextDouble();
                entrada.nextLine();
                return numero;
            } catch (InputMismatchException e) {
                System.out.println("Digite um número válido!");
                entrada.nextLine();
            }
        }
    }

    // Lê um texto e não aceita vazio.
    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        String texto = entrada.nextLine();

        while (texto.trim().isEmpty()) {
            System.out.println("Não pode ficar vazio!");
            System.out.print(mensagem);
            texto = entrada.nextLine();
        }

        return texto;
    }

    // Lê uma quantidade que não pode ser negativa.
    public static int lerQuantidade(String mensagem) {
        int quantidade = lerInteiro(mensagem);

        while (quantidade < 0) {
            System.out.println("A quantidade não pode ser negativa!");
            quantidade = lerInteiro(mensagem);
        }

        return quantidade;
    }

    // Lê um preço que não pode ser negativo.
   public static double lerPreco(String mensagem) {
    double preco = lerDecimal(mensagem);

    while (preco < 0 || !Double.isFinite(preco)) {
        System.out.println("Digite um preço válido e não negativo!");
        preco = lerDecimal(mensagem);
    }

    return preco;
}
    


    //dashboard onde tem todas as informações sobre o estoque
    public static void telaDashboard() {

        int unidadesTotal = 0;
        int disponiveis = 0;
        int estoqueBaixo = 0;
        int esgotados = 0;

        double valorEstoque = 0;
        double totalII = 0;
        double totalIPI = 0;

        // soma todos os totais de todos os produtos
        for (Produto p : produtos) {

            unidadesTotal += p.quantidade;
            valorEstoque += p.preco * p.quantidade;
            totalII += p.tributacao.calcularII(p.preco) * p.quantidade;
            totalIPI += p.tributacao.calcularIPI(p.preco) * p.quantidade;

            if (p.quantidade == 0) {
                esgotados++;
            } else  {
                disponiveis++;
                if (p.quantidade <= limiteEstoqueBaixo) {
                    estoqueBaixo++;
                }
            }
        }

        System.out.println("██████╗  █████╗ ███████╗██╗  ██╗██████╗  ██████╗  █████╗ ██████╗ ██████╗ \n" +
                           "██╔══██╗██╔══██╗██╔════╝██║  ██║██╔══██╗██╔═══██╗██╔══██╗██╔══██╗██╔══██╗\n" +
                           "██║  ██║███████║███████╗███████║██████╔╝██║   ██║███████║██████╔╝██║  ██║\n" +
                           "██║  ██║██╔══██║╚════██║██╔══██║██╔══██╗██║   ██║██╔══██║██╔══██╗██║  ██║\n" +
                           "██████╔╝██║  ██║███████║██║  ██║██████╔╝╚██████╔╝██║  ██║██║  ██║██████╔╝\n" +
                           "╚═════╝ ╚═╝  ╚═╝╚══════╝╚═╝  ╚═╝╚═════╝  ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═╝╚═════╝ \n");
        System.out.println("Produtos cadastrados: " + produtos.size());
        System.out.println("Unidades em estoque: " + unidadesTotal);
        System.out.println("Produtos disponíveis: " + disponiveis);
        System.out.println("Estoque baixo: " + estoqueBaixo);
        System.out.println("Produtos esgotados: " + esgotados);
        System.out.printf("Valor de aquisição do estoque: R$ %.2f%n", valorEstoque);
        System.out.printf("II estimado: R$ %.2f%n", totalII);
        System.out.printf("IPI estimado: R$ %.2f%n", totalIPI);
        System.out.printf("Total de impostos: R$ %.2f%n", totalII + totalIPI);

        verificarAlertas();
    }

    // Mostra os produtos esgotados ou com estoque baixo
    public static void verificarAlertas() {

        System.out.println("\n**** ALERTAS DE ESTOQUE ****");

        boolean existeAlerta = false;

        for (Produto p : produtos) {
            if (p.quantidade == 0) {
                System.out.println("[ESGOTADO] " + p.nome);
                existeAlerta = true;
            } else if (p.quantidade <= limiteEstoqueBaixo) {
                System.out.println("[ESTOQUE BAIXO] " + p.nome + " | Quantidade: " + p.quantidade);
                existeAlerta = true;
            }
        }

        if (!existeAlerta) {
            System.out.println("Nenhum alerta de estoque no momento.");
        }
    }


    public static void telaMenuProdutos() {

        int escolha;

        do {
            System.out.println("\n ██████╗ ███████╗██████╗ ███████╗███╗   ██╗ ██████╗██╗ █████╗ ███╗   ███╗███████╗███╗   ██╗████████╗ ██████╗     ██████╗ ███████╗\n" +
                    "██╔════╝ ██╔════╝██╔══██╗██╔════╝████╗  ██║██╔════╝██║██╔══██╗████╗ ████║██╔════╝████╗  ██║╚══██╔══╝██╔═══██╗    ██╔══██╗██╔════╝\n" +
                    "██║  ███╗█████╗  ██████╔╝█████╗  ██╔██╗ ██║██║     ██║███████║██╔████╔██║█████╗  ██╔██╗ ██║   ██║   ██║   ██║    ██║  ██║█████╗  \n" +
                    "██║   ██║██╔══╝  ██╔══██╗██╔══╝  ██║╚██╗██║██║     ██║██╔══██║██║╚██╔╝██║██╔══╝  ██║╚██╗██║   ██║   ██║   ██║    ██║  ██║██╔══╝  \n" +
                    "╚██████╔╝███████╗██║  ██║███████╗██║ ╚████║╚██████╗██║██║  ██║██║ ╚═╝ ██║███████╗██║ ╚████║   ██║   ╚██████╔╝    ██████╔╝███████╗\n" +
                    " ╚═════╝ ╚══════╝╚═╝  ╚═╝╚══════╝╚═╝  ╚═══╝ ╚═════╝╚═╝╚═╝  ╚═╝╚═╝     ╚═╝╚══════╝╚═╝  ╚═══╝   ╚═╝    ╚═════╝     ╚═════╝ ╚══════╝\n" +
                    "                                                                                                                                 \n" +
                    "██████╗ ██████╗  ██████╗ ██████╗ ██╗   ██╗████████╗ ██████╗ ███████╗                                                             \n" +
                    "██╔══██╗██╔══██╗██╔═══██╗██╔══██╗██║   ██║╚══██╔══╝██╔═══██╗██╔════╝                                                             \n" +
                    "██████╔╝██████╔╝██║   ██║██║  ██║██║   ██║   ██║   ██║   ██║███████╗                                                             \n" +
                    "██╔═══╝ ██╔══██╗██║   ██║██║  ██║██║   ██║   ██║   ██║   ██║╚════██║                                                             \n" +
                    "██║     ██║  ██║╚██████╔╝██████╔╝╚██████╔╝   ██║   ╚██████╔╝███████║                                                             \n" +
                    "╚═╝     ╚═╝  ╚═╝ ╚═════╝ ╚═════╝  ╚═════╝    ╚═╝    ╚═════╝ ╚══════╝   \n");
            System.out.println("[1] Listar produtos");
            System.out.println("[2] Cadastrar produto");
            System.out.println("[3] Buscar produto");
            System.out.println("[4] Alterar produto");
            System.out.println("[5] Excluir produto");
            System.out.println("[0] Voltar");

            escolha = lerInteiro("\nEscolha: ");

            switch (escolha) {
                case 1:
                    listarProdutos();
                    break;
                case 2:
                    cadastrarProduto();
                    break;
                case 3:
                    buscarProduto();
                    break;
                case 4:
                    alterarProduto();
                    break;
                case 5:
                    excluirProduto();
                    break;
                case 0:
                    System.out.println("Voltando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (escolha != 0);
    }

    // declara o ncm e os impostos
    public static Tributacao definirTributacao(String categoria) {

        switch (categoria.trim().toLowerCase()) {
            case "placa mãe":
            case "placa mae":
                return new Tributacao("8473.30.41", 0.108, 0.15);
            case "memória ram":
            case "memoria ram":
                return new Tributacao("8473.30.42", 0.108, 0.15);
            case "ssd":
                return new Tributacao("8471.70.40", 0.108, 0.0975);
            case "hd":
                return new Tributacao("8471.70.10", 0.072, 0.0975);
            case "gabinete com fonte":
                return new Tributacao("8473.30.11", 0.108, 0.065);
            case "cooler":
                return new Tributacao("8414.59.90", 0.126, 0.0);
            case "fonte":
                return new Tributacao("8504.40.90", 0.126, 0.0975);
            case "processador":
                return new Tributacao("8542.31.10", 0.0, 0.013);
            case "placa de vídeo":
            case "placa de video":
                return new Tributacao("8473.30.43", 0.108, 0.15);
            default:
                return null;
        }
    }

    // busca um produto pelo nome
    public static Produto buscarPorNome(String nome) {

        for (Produto p : produtos) {
            if (p.nome.equalsIgnoreCase(nome.trim())) {
                return p;
            }
        }

        return null;
    }

    // mostra todas as informações de um produto
    public static void mostrarProduto(Produto p) {

        double valorII = p.tributacao.calcularII(p.preco);
        double valorIPI = p.tributacao.calcularIPI(p.preco);
        double custoTotal = p.tributacao.calcularCustoTotal(p.preco);
        double precoVenda = p.tributacao.calcularPrecoVenda(custoTotal, margemLucro);

        System.out.println("Nome: " + p.nome);
        System.out.println("Categoria: " + p.categoria);
        System.out.println("NCM: " + p.tributacao.ncm);
        System.out.println("Quantidade: " + p.quantidade);
        System.out.printf("Valor de aquisição: R$ %.2f%n", p.preco);
        System.out.printf("II: R$ %.2f%n", valorII);
        System.out.printf("IPI: R$ %.2f%n", valorIPI);
        System.out.printf("Custo total: R$ %.2f%n", custoTotal);
        System.out.printf("Preço de venda (%.0f%%): R$ %.2f%n", margemLucro, precoVenda);
    }

    public static void cadastrarProduto() {

        System.out.println("\n      CADASTRAR PRODUTO      ");

        String nome = lerTexto("Nome do produto: ");

        // Não permite dois produtos com o mesmo nome
        if (buscarPorNome(nome) != null) {
            System.out.println("Já existe um produto com esse nome!");
            return;
        }

        System.out.println("\nCategorias disponíveis:");
        System.out.println("Placa mãe | Memória RAM | SSD | HD");
        System.out.println("Gabinete com fonte | Cooler | Fonte | Processador | Placa de vídeo");

        String categoria = lerTexto("\nCategoria: ");
        Tributacao tributacao = definirTributacao(categoria);

        // Repete até digitar uma categoria que existe
        while (tributacao == null) {
            System.out.println("Categoria inválida!");
            categoria = lerTexto("Digite novamente: ");
            tributacao = definirTributacao(categoria);
        }

        int quantidade = lerQuantidade("Quantidade em estoque: ");
        double preco = lerPreco("Valor de aquisição (R$): ");

        Produto novo = new Produto(nome.trim(), categoria.trim(), quantidade, preco, tributacao);
        produtos.add(novo);

        System.out.println("\nProduto cadastrado com sucesso!");
    }

    public static void listarProdutos() {

        System.out.println("\n       LISTA DE PRODUTOS      ");

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        for (Produto p : produtos) {
            System.out.println("\n------------------------------");
            mostrarProduto(p);
        }
    }

    public static void buscarProduto() {

        System.out.println("\n      BUSCAR PRODUTO      ");

        String nome = lerTexto("Digite o nome do produto: ");
        Produto p = buscarPorNome(nome);

        if (p == null) {
            System.out.println("Produto não encontrado.");
        } else {
            System.out.println("\nProduto encontrado!");
            mostrarProduto(p);
        }
    }

    public static void alterarProduto() {

        System.out.println("\n      ALTERAR PRODUTO      ");

        String nome = lerTexto("Digite o nome do produto: ");
        Produto p = buscarPorNome(nome);

        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("\nO que deseja alterar?");
        System.out.println("[1] Nome");
        System.out.println("[2] Categoria");
        System.out.println("[3] Quantidade");
        System.out.println("[4] Preço");
        System.out.println("[0] Cancelar");

        int escolha = lerInteiro("Escolha: ");

        switch (escolha) {
            case 1:
                String novoNome = lerTexto("Novo nome: ");
                // Só barra se existir OUTRO produto com esse nome
                Produto outro = buscarPorNome(novoNome);
                if (outro != null && outro != p) {
                    System.out.println("Já existe um produto com esse nome!");
                    return;
                }
                p.nome = novoNome.trim();
                break;

            case 2:
                String novaCategoria = lerTexto("Nova categoria: ");
                Tributacao novaTributacao = definirTributacao(novaCategoria);
                if (novaTributacao == null) {
                    System.out.println("Categoria inválida!");
                    return;
                }
                p.categoria = novaCategoria.trim();
                p.tributacao = novaTributacao;   // a tributação muda junto com a categoria
                break;

            case 3:
                p.quantidade = lerQuantidade("Nova quantidade: ");
                break;

            case 4:
                p.preco = lerPreco("Novo preço (R$): ");
                break;

            case 0:
                System.out.println("Alteração cancelada.");
                return;

            default:
                System.out.println("Opção inválida!");
                return;
        }

        System.out.println("Produto alterado com sucesso!");
    }

    public static void excluirProduto() {

        System.out.println("\n     EXCLUIR PRODUTO     ");

        String nome = lerTexto("Digite o nome do produto: ");
        Produto p = buscarPorNome(nome);

        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("\nProduto: " + p.nome + " | Quantidade: " + p.quantidade);
        String confirmacao = lerTexto("Deseja realmente excluir? (s/n): ");

        if (confirmacao.equalsIgnoreCase("S")) {
            produtos.remove(p);
            System.out.println("Produto excluído com sucesso!");
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }

// movimentacao do estoque( entrada e saida) saida n pode ser maior q o estoque
    public static void telaMenuMovimentacoes() {

        int escolha;

        do {
            System.out.println("\n███╗   ███╗ ██████╗ ██╗   ██╗██╗███╗   ███╗███████╗███╗   ██╗████████╗ █████╗  ██████╗ █████╗  ██████╗ \n" +
                    "████╗ ████║██╔═══██╗██║   ██║██║████╗ ████║██╔════╝████╗  ██║╚══██╔══╝██╔══██╗██╔════╝██╔══██╗██╔═══██╗\n" +
                    "██╔████╔██║██║   ██║██║   ██║██║██╔████╔██║█████╗  ██╔██╗ ██║   ██║   ███████║██║     ███████║██║   ██║\n" +
                    "██║╚██╔╝██║██║   ██║╚██╗ ██╔╝██║██║╚██╔╝██║██╔══╝  ██║╚██╗██║   ██║   ██╔══██║██║     ██╔══██║██║   ██║\n" +
                    "██║ ╚═╝ ██║╚██████╔╝ ╚████╔╝ ██║██║ ╚═╝ ██║███████╗██║ ╚████║   ██║   ██║  ██║╚██████╗██║  ██║╚██████╔╝\n" +
                    "╚═╝     ╚═╝ ╚═════╝   ╚═══╝  ╚═╝╚═╝     ╚═╝╚══════╝╚═╝  ╚═══╝   ╚═╝   ╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝ ╚═════╝ \n" +
                    "                                                                                                       \n" +
                    "██████╗ ███████╗    ███████╗███████╗████████╗ ██████╗  ██████╗ ██╗   ██╗███████╗                       \n" +
                    "██╔══██╗██╔════╝    ██╔════╝██╔════╝╚══██╔══╝██╔═══██╗██╔═══██╗██║   ██║██╔════╝                       \n" +
                    "██║  ██║█████╗      █████╗  ███████╗   ██║   ██║   ██║██║   ██║██║   ██║█████╗                         \n" +
                    "██║  ██║██╔══╝      ██╔══╝  ╚════██║   ██║   ██║   ██║██║▄▄ ██║██║   ██║██╔══╝                         \n" +
                    "██████╔╝███████╗    ███████╗███████║   ██║   ╚██████╔╝╚██████╔╝╚██████╔╝███████╗                       \n" +
                    "╚═════╝ ╚══════╝    ╚══════╝╚══════╝   ╚═╝    ╚═════╝  ╚══▀▀═╝  ╚═════╝ ╚══════╝");
            System.out.println("[1] Registrar entrada");
            System.out.println("[2] Registrar saída");
            System.out.println("[3] Consultar histórico");
            System.out.println("[0] Voltar");

            escolha = lerInteiro("\nEscolha: ");

            switch (escolha) {
                case 1:
                    movimentarEstoque(true);    // true = entrada
                    break;
                case 2:
                    movimentarEstoque(false);   // false = saída
                    break;
                case 3:
                    listarMovimentacoes();
                    break;
                case 0:
                    System.out.println("Voltando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (escolha != 0);
    }

    public static void movimentarEstoque(boolean ehEntrada) {

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        String nome = lerTexto("\nDigite o nome do produto: ");
        Produto p = buscarPorNome(nome);

        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("Estoque atual de " + p.nome + ": " + p.quantidade);

        int quantidade = lerInteiro("Digite a quantidade: ");

        while (quantidade <= 0) {
            System.out.println("A quantidade deve ser maior que zero.");
            quantidade = lerInteiro("Digite a quantidade: ");
        }

        if (ehEntrada) {
            p.quantidade += quantidade;
            movimentacoes.add(new Movimentacao(p.nome, "Entrada", quantidade));
            System.out.println("Entrada registrada com sucesso!");
        } else {
            // Não deixa o estoque ficar negativo
            if (quantidade > p.quantidade) {
                System.out.println("Estoque insuficiente para realizar essa saída.");
                return;
            }
            p.quantidade -= quantidade;
            movimentacoes.add(new Movimentacao(p.nome, "Saída", quantidade));
            System.out.println("Saída registrada com sucesso!");
        }

        System.out.println("Novo estoque: " + p.quantidade);
    }

    public static void listarMovimentacoes() {

        System.out.println("\n      HISTÓRICO DE MOVIMENTAÇÕES      ");

        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
            return;
        }

        for (Movimentacao m : movimentacoes) {
            System.out.println(m.tipo + " | " + m.nomeProduto + " | Quantidade: " + m.quantidade);
        }
    }


//exporta o csv
    public static void exportarCSV() {

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado para exportar.");
            return;
        }

        String arquivo = "estoque.csv";

        // try-with-resources: o arquivo é fechado sozinho no final
        try (FileWriter escritor = new FileWriter(arquivo)) {

            // Primeira linha: cabeçalho das colunas (separadas por ;)
            escritor.write("Nome;Categoria;NCM;Quantidade;Aquisicao;II;IPI;Custo Total;Preco de Venda\n");

            for (Produto p : produtos) {

                double valorII = p.tributacao.calcularII(p.preco);
                double valorIPI = p.tributacao.calcularIPI(p.preco);
                double custoTotal = p.tributacao.calcularCustoTotal(p.preco);
                double precoVenda = p.tributacao.calcularPrecoVenda(custoTotal, margemLucro);

                // replace troca o ponto por vírgula, como o Excel em português espera
                String linha = p.nome + ";" + p.categoria + ";" + p.tributacao.ncm + ";" + p.quantidade + ";"
                        + String.format("%.2f", p.preco).replace(".", ",") + ";"
                        + String.format("%.2f", valorII).replace(".", ",") + ";"
                        + String.format("%.2f", valorIPI).replace(".", ",") + ";"
                        + String.format("%.2f", custoTotal).replace(".", ",") + ";"
                        + String.format("%.2f", precoVenda).replace(".", ",") + "\n";

                escritor.write(linha);
            }

            System.out.println("Arquivo CSV exportado com sucesso: " + arquivo);

        } catch (IOException e) {
            System.out.println("Erro ao exportar CSV: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        int escolha;

        do {
            System.out.println("+====================================================================================================================+\n" +
                    "| ▄█████ ██ ▄█████ ██████ ██████ ██▄  ▄██ ▄████▄   ████▄  ██████   ██████ ▄█████ ██████ ▄████▄ ▄█████▄ ██  ██ ██████ |\n" +
                    "| ▀▀▀▄▄▄ ██ ▀▀▀▄▄▄   ██   ██▄▄   ██ ▀▀ ██ ██▄▄██   ██  ██ ██▄▄     ██▄▄   ▀▀▀▄▄▄   ██   ██  ██ ██ ▄ ██ ██  ██ ██▄▄   |\n" +
                    "| █████▀ ██ █████▀   ██   ██▄▄▄▄ ██    ██ ██  ██   ████▀  ██▄▄▄▄   ██▄▄▄▄ █████▀   ██   ▀████▀ ▀█████▀ ▀████▀ ██▄▄▄▄ |\n" +
                    "+====================================================================================================================+\n" +
                    "| Início                                                                                                             |\n" +
                    "+--------------------------------------------------------------------------------------------------------------------+\n" +
                    "|                                                                                                                    |\n" +
                    "|   [1] Dashboard                                                                                                    |\n" +
                    "|   [2] Gerenciamento de produtos                                                                                    |\n" +
                    "|   [3] Movimentações de estoque                                                                                     |\n" +
                    "|   [4] Exportar CSV                                                                                                |\n" +
                    "|   [0] Sair                                                                                                         |\n" +
                    "|                                                                                                                    |\n" +
                    "+--------------------------------------------------------------------------------------------------------------------+\n" +
                    " Escolha uma opção: ");


            escolha = lerInteiro("\nEscolha: ");

            switch (escolha) {
                case 1:
                    telaDashboard();
                    break;
                case 2:
                    telaMenuProdutos();
                    break;
                case 3:
                    telaMenuMovimentacoes();
                    break;
                case 4:
                    exportarCSV();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (escolha != 0);

        entrada.close();
    }
}


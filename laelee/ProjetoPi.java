
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.io.FileWriter;
import java.io.IOException;

public class ProjetoPi {

    // Lista que armazena os produtos cadastrados.
    static ArrayList<Produto> produtos = new ArrayList<>();

    // Lista que armazena o histórico de movimentações.
    static ArrayList<Movimentacao> movimentacoes = new ArrayList<>();

    // Scanner compartilhado pelos métodos da classe.
    static Scanner entrada = new Scanner(System.in);


    // MÉTODO PRINCIPAL
    public static void main(String[] args) {

        int escolha;

        do {

            telaInicio();

            System.out.println("\n[1] Dashboard");
            System.out.println("[2] Gerenciamento de produtos");
            System.out.println("[3] Exportar CSV");
            System.out.println("[4] Movimentações de estoque");
            System.out.println("[0] Sair");

            System.out.print("\nEscolha: ");

            escolha = lerOpcao();

            switch (escolha) {

                case 1:
                    telaDashboard();
                    break;

                case 2:
                    telaMenuProdutos();
                    break;

                case 3:
                    exportarCSV();
                    break;

                case 4:
                    telaMenuMovimentacoes();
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


    // LER OPÇÕES DOS MENUS
    public static int lerOpcao() {

        while (!entrada.hasNextInt()) {

            System.out.println("Digite apenas números!");
            entrada.nextLine();

            System.out.print("Escolha novamente: ");
        }

        int escolha = entrada.nextInt();
        entrada.nextLine();

        return escolha;
    }


    // TELA INICIAL
    public static void telaInicio() {

        LocalDate dataAtual = LocalDate.now();

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("\n======================================");
        System.out.println("       SISTEMA DE GERENCIAMENTO");
        System.out.println("======================================");

        System.out.println("Data: " + dataAtual.format(formato));
    }


    // DASHBOARD
    public static void telaDashboard() {

        int produtosCadastrados = produtos.size();

        int quantidadeTotal = 0;
        int produtosDisponiveis = 0;
        int estoqueBaixo = 0;
        int estoqueVazio = 0;

        double valorTotalEstoque = 0;
        double II_total = 0;
        double IPI_total = 0;

        for (Produto p : produtos) {

            quantidadeTotal += p.quantidade;

            valorTotalEstoque += p.preco * p.quantidade;

            II_total += p.tributacao.calcularII(p.preco) * p.quantidade;
            IPI_total += p.tributacao.calcularIPI(p.preco) * p.quantidade;

            if (p.quantidade > 0) {
                produtosDisponiveis++;
            }

            if (p.quantidade > 0 && p.quantidade <= 5) {
                estoqueBaixo++;
            }

            if (p.quantidade == 0) {
                estoqueVazio++;
            }
        }

        double totalEstimado = II_total + IPI_total;

        System.out.println("\n========== DASHBOARD ==========");
        System.out.println("Produtos cadastrados: " + produtosCadastrados);
        System.out.println("Unidades em estoque: " + quantidadeTotal);
        System.out.println("Produtos disponíveis: " + produtosDisponiveis);
        System.out.println("Estoque baixo: " + estoqueBaixo);
        System.out.println("Estoque vazio: " + estoqueVazio);

        System.out.printf("Valor de aquisição do estoque: R$ %.2f%n", valorTotalEstoque);
        System.out.printf("II estimado: R$ %.2f%n", II_total);
        System.out.printf("IPI estimado: R$ %.2f%n", IPI_total);
        System.out.printf("Total de impostos: R$ %.2f%n", totalEstimado);

        verificarAlertas();
    }


    // ALERTAS DE ESTOQUE
    public static void verificarAlertas() {

        System.out.println("\n========== ALERTAS DE ESTOQUE ==========");

        boolean existeAlerta = false;

        for (Produto p : produtos) {

            if (p.quantidade == 0) {

                System.out.println("[ESGOTADO] " + p.nome);
                existeAlerta = true;

            } else if (p.quantidade <= 5) {

                System.out.println("[ESTOQUE BAIXO] " + p.nome
                        + " | Quantidade: " + p.quantidade);

                existeAlerta = true;
            }
        }

        if (!existeAlerta) {
            System.out.println("Nenhum alerta de estoque no momento.");
        }

        System.out.println("========================================");
    }


    // MENU DE PRODUTOS
    public static void telaMenuProdutos() {

        int escolha;

        do {

            System.out.println("\n===== GERENCIAMENTO DE PRODUTOS =====");
            System.out.println("[1] Listar produtos");
            System.out.println("[2] Cadastrar produto");
            System.out.println("[3] Buscar produto");
            System.out.println("[4] Excluir produto");
            System.out.println("[5] Alterar produto");
            System.out.println("[0] Voltar");

            System.out.print("\nEscolha: ");

            escolha = lerOpcao();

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
                    excluirProduto();
                    break;

                case 5:
                    alterarProduto();
                    break;

                case 0:
                    System.out.println("Voltando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (escolha != 0);
    }


    // DEFINIR TRIBUTAÇÃO
    public static Tributacao definirTributacao(String categoria) {

        switch (categoria.trim().toLowerCase()) {

            case "placa mãe":
                return new Tributacao("8473.30.41", 0.108, 0.15);

            case "memória ram":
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

            default:
                return null;
        }
    }


    // CADASTRAR PRODUTO
    public static void cadastrarProduto() {

        System.out.println("\n===== CADASTRAR PRODUTO =====");

        System.out.print("Nome do produto: ");
        String nome = entrada.nextLine();

        while (nome.trim().isEmpty()) {

            System.out.println("O nome não pode ficar vazio!");
            System.out.print("Digite novamente: ");

            nome = entrada.nextLine();
        }

        System.out.println("\nCategorias disponíveis:");
        System.out.println("Placa mãe | Memória RAM | SSD | HD");
        System.out.println("Gabinete com fonte | Cooler | Fonte | Processador");

        System.out.print("\nCategoria: ");
        String categoria = entrada.nextLine();

        Tributacao tributacao = definirTributacao(categoria);

        while (tributacao == null) {

            System.out.println("Categoria inválida!");
            System.out.print("Digite novamente: ");

            categoria = entrada.nextLine();

            tributacao = definirTributacao(categoria);
        }

        int quantidade;

        while (true) {

            System.out.print("Quantidade em estoque: ");

            try {

                quantidade = entrada.nextInt();

                if (quantidade < 0) {
                    System.out.println("A quantidade não pode ser negativa!");
                    continue;
                }

                entrada.nextLine();
                break;

            } catch (InputMismatchException e) {

                System.out.println("Digite uma quantidade válida!");
                entrada.nextLine();
            }
        }

        double preco;

        while (true) {

            System.out.print("Valor de aquisição: R$ ");

            try {

                preco = entrada.nextDouble();

                if (preco < 0) {
                    System.out.println("O preço não pode ser negativo!");
                    continue;
                }

                entrada.nextLine();
                break;

            } catch (InputMismatchException e) {

                System.out.println("Digite um preço válido!");
                entrada.nextLine();
            }
        }

        Produto novoProduto = new Produto(
                nome, categoria, quantidade, preco, tributacao
        );

        produtos.add(novoProduto);

        System.out.println("\nProduto cadastrado com sucesso!");
    }


    // LISTAR PRODUTOS
    public static void listarProdutos() {

        System.out.println("\n===== LISTA DE PRODUTOS =====");

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        for (Produto p : produtos) {

            double valorII = p.tributacao.calcularII(p.preco);
            double valorIPI = p.tributacao.calcularIPI(p.preco);

            double custoTotal = p.tributacao.calcularCustoTotal(p.preco);

            double precoVenda = p.tributacao.calcularPrecoVenda(custoTotal, 30);

            System.out.println("\n------------------------------");
            System.out.println("Nome: " + p.nome);
            System.out.println("Categoria: " + p.categoria);
            System.out.println("NCM: " + p.tributacao.ncm);
            System.out.println("Quantidade: " + p.quantidade);

            System.out.printf("Valor de aquisição: R$ %.2f%n", p.preco);
            System.out.printf("II: R$ %.2f%n", valorII);
            System.out.printf("IPI: R$ %.2f%n", valorIPI);
            System.out.printf("Custo total: R$ %.2f%n", custoTotal);
            System.out.printf("Preço de venda (30%%): R$ %.2f%n", precoVenda);
        }
    }


    // BUSCAR PRODUTO
    public static void buscarProduto() {

        System.out.println("\n===== BUSCAR PRODUTO =====");

        System.out.print("Digite o nome do produto: ");
        String nomeBusca = entrada.nextLine();

        boolean encontrado = false;

        for (Produto p : produtos) {

            if (p.nome.equalsIgnoreCase(nomeBusca)) {

                double valorII = p.tributacao.calcularII(p.preco);
                double valorIPI = p.tributacao.calcularIPI(p.preco);
                double custoTotal = p.tributacao.calcularCustoTotal(p.preco);
                double precoVenda = p.tributacao.calcularPrecoVenda(custoTotal, 30);

                System.out.println("\nProduto encontrado!");
                System.out.println("Nome: " + p.nome);
                System.out.println("Categoria: " + p.categoria);
                System.out.println("NCM: " + p.tributacao.ncm);
                System.out.println("Quantidade: " + p.quantidade);

                System.out.printf("Aquisição: R$ %.2f%n", p.preco);
                System.out.printf("II: R$ %.2f%n", valorII);
                System.out.printf("IPI: R$ %.2f%n", valorIPI);
                System.out.printf("Custo total: R$ %.2f%n", custoTotal);
                System.out.printf("Preço de venda (30%%): R$ %.2f%n", precoVenda);

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Produto não encontrado.");
        }
    }


    // EXCLUIR PRODUTO
    public static void excluirProduto() {

        System.out.println("\n===== EXCLUIR PRODUTO =====");

        System.out.print("Digite o nome do produto: ");
        String nomeExcluir = entrada.nextLine();

        boolean encontrado = false;

        for (Produto p : produtos) {

            if (p.nome.equalsIgnoreCase(nomeExcluir)) {

                System.out.println("\nProduto encontrado!");
                System.out.println("Nome: " + p.nome);
                System.out.println("Categoria: " + p.categoria);
                System.out.println("Quantidade: " + p.quantidade);

                System.out.print("\nDeseja realmente excluir? (S/N): ");
                String confirmacao = entrada.nextLine();

                if (confirmacao.equalsIgnoreCase("S")) {

                    // Evita manter histórico apontando para um produto excluído.
                    movimentacoes.removeIf(m -> m.produto == p);

                    produtos.remove(p);

                    System.out.println("Produto excluído com sucesso!");

                } else {

                    System.out.println("Exclusão cancelada.");
                }

                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Produto não encontrado.");
        }
    }


    // ALTERAR PRODUTO
    public static void alterarProduto() {

        System.out.println("\n===== ALTERAR PRODUTO =====");

        System.out.print("Digite o nome do produto: ");
        String nomeBusca = entrada.nextLine();

        Produto produtoEncontrado = null;

        for (Produto p : produtos) {

            if (p.nome.equalsIgnoreCase(nomeBusca)) {
                produtoEncontrado = p;
                break;
            }
        }

        if (produtoEncontrado == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("\nProduto encontrado!");
        System.out.println("Nome: " + produtoEncontrado.nome);
        System.out.println("Categoria: " + produtoEncontrado.categoria);
        System.out.println("Quantidade: " + produtoEncontrado.quantidade);
        System.out.printf("Preço: R$ %.2f%n", produtoEncontrado.preco);

        System.out.println("\nO que deseja alterar?");
        System.out.println("[1] Nome");
        System.out.println("[2] Categoria");
        System.out.println("[3] Quantidade");
        System.out.println("[4] Preço");
        System.out.println("[0] Cancelar");

        System.out.print("Escolha: ");
        int escolha = lerOpcao();

        switch (escolha) {

            case 1:

                System.out.print("Novo nome: ");
                String novoNome = entrada.nextLine();

                if (novoNome.trim().isEmpty()) {
                    System.out.println("Nome inválido!");
                    return;
                }

                produtoEncontrado.nome = novoNome;
                break;


            case 2:

                System.out.print("Nova categoria: ");
                String novaCategoria = entrada.nextLine();

                if (novaCategoria.trim().isEmpty()) {
                    System.out.println("Categoria inválida!");
                    return;
                }

                Tributacao novaTributacao = definirTributacao(novaCategoria);

                if (novaTributacao == null) {
                    System.out.println("Categoria sem tributação cadastrada!");
                    return;
                }

                produtoEncontrado.categoria = novaCategoria;
                produtoEncontrado.tributacao = novaTributacao;
                break;


            case 3:

                int novaQuantidade;

                while (true) {

                    System.out.print("Nova quantidade: ");

                    try {

                        novaQuantidade = entrada.nextInt();

                        if (novaQuantidade < 0) {
                            System.out.println("A quantidade não pode ser negativa!");
                            continue;
                        }

                        entrada.nextLine();
                        break;

                    } catch (InputMismatchException e) {

                        System.out.println("Digite uma quantidade válida!");
                        entrada.nextLine();
                    }
                }

                produtoEncontrado.quantidade = novaQuantidade;
                break;


            case 4:

                double novoPreco;

                while (true) {

                    System.out.print("Novo preço: R$ ");

                    try {

                        novoPreco = entrada.nextDouble();

                        if (novoPreco < 0) {
                            System.out.println("O preço não pode ser negativo!");
                            continue;
                        }

                        entrada.nextLine();
                        break;

                    } catch (InputMismatchException e) {

                        System.out.println("Digite um preço válido!");
                        entrada.nextLine();
                    }
                }

                produtoEncontrado.preco = novoPreco;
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


    // EXPORTAR CSV
    public static void exportarCSV() {

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado para exportar.");
            return;
        }

        String arquivo = "estoque.csv";

        try (FileWriter escritor = new FileWriter(arquivo)) {

            escritor.write("Nome;Categoria;NCM;Quantidade;Aquisicao;II;IPI;Custo Total;Preco de Venda\n");

            for (Produto p : produtos) {

                double valorII = p.tributacao.calcularII(p.preco);
                double valorIPI = p.tributacao.calcularIPI(p.preco);
                double custoTotal = p.tributacao.calcularCustoTotal(p.preco);
                double precoVenda = p.tributacao.calcularPrecoVenda(custoTotal, 30);

                String linha =
                        p.nome + ";" +
                        p.categoria + ";" +
                        p.tributacao.ncm + ";" +
                        p.quantidade + ";" +
                        String.format("%.2f", p.preco).replace(".", ",") + ";" +
                        String.format("%.2f", valorII).replace(".", ",") + ";" +
                        String.format("%.2f", valorIPI).replace(".", ",") + ";" +
                        String.format("%.2f", custoTotal).replace(".", ",") + ";" +
                        String.format("%.2f", precoVenda).replace(".", ",") + "\n";

                escritor.write(linha);
            }

            System.out.println("Arquivo CSV exportado com sucesso!");
            System.out.println("Arquivo: " + arquivo);

        } catch (IOException e) {
            System.out.println("Erro ao exportar CSV: " + e.getMessage());
        }
    }


    // MENU DE MOVIMENTAÇÕES
    public static void telaMenuMovimentacoes() {

        int escolha;

        do {

            System.out.println("\n===== MOVIMENTAÇÕES DE ESTOQUE =====");
            System.out.println("[1] Registrar entrada");
            System.out.println("[2] Registrar saída");
            System.out.println("[3] Consultar histórico");
            System.out.println("[0] Voltar");

            System.out.print("\nEscolha: ");

            escolha = lerOpcao();

            switch (escolha) {

                case 1:
                    movimentarEstoque(1);
                    break;

                case 2:
                    movimentarEstoque(2);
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


    // REGISTRAR ENTRADA OU SAÍDA
    public static void movimentarEstoque(int tipo) {

        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        System.out.println("\n========== MOVIMENTAÇÃO DE ESTOQUE ==========");

        System.out.print("Digite o nome do produto: ");
        String nome = entrada.nextLine();

        Produto produtoEncontrado = null;

        for (Produto p : produtos) {

            if (p.nome.equalsIgnoreCase(nome)) {
                produtoEncontrado = p;
                break;
            }
        }

        if (produtoEncontrado == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.println("\nProduto: " + produtoEncontrado.nome);
        System.out.println("Estoque atual: " + produtoEncontrado.quantidade);

        int quantidade;

        while (true) {

            System.out.print("Digite a quantidade: ");

            try {

                quantidade = entrada.nextInt();
                entrada.nextLine();

                if (quantidade <= 0) {
                    System.out.println("A quantidade deve ser maior que zero.");
                    continue;
                }

                break;

            } catch (InputMismatchException e) {

                System.out.println("Digite uma quantidade válida.");
                entrada.nextLine();
            }
        }

        if (tipo == 1) {

            produtoEncontrado.quantidade += quantidade;

            movimentacoes.add(
                    new Movimentacao(produtoEncontrado, "Entrada", quantidade)
            );

            System.out.println("Entrada registrada com sucesso!");

        } else if (tipo == 2) {

            if (quantidade > produtoEncontrado.quantidade) {
                System.out.println("Estoque insuficiente para realizar essa saída.");
                return;
            }

            produtoEncontrado.quantidade -= quantidade;

            movimentacoes.add(
                    new Movimentacao(produtoEncontrado, "Saída", quantidade)
            );

            System.out.println("Saída registrada com sucesso!");

        } else {

            System.out.println("Tipo de movimentação inválido.");
            return;
        }

        System.out.println("Novo estoque: " + produtoEncontrado.quantidade);
    }


    // LISTAR HISTÓRICO DE MOVIMENTAÇÕES
    public static void listarMovimentacoes() {

        System.out.println("\n========== HISTÓRICO DE MOVIMENTAÇÕES ==========");

        if (movimentacoes.isEmpty()) {
            System.out.println("Nenhuma movimentação registrada.");
            return;
        }

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        for (Movimentacao m : movimentacoes) {

            System.out.println("\n--------------------------------");
            System.out.println("Produto: " + m.produto.nome);
            System.out.println("Tipo: " + m.tipo);
            System.out.println("Quantidade: " + m.quantidade);
            System.out.println("Data: " + m.data.format(formato));
        }

        System.out.println("--------------------------------");
    }

}

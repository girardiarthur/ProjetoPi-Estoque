
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.io.FileWriter;
import java.io.IOException;

public class ProjetoPi {

    /*
     * ARRAYLIST:
     * Estrutura que permite armazenar vários objetos Produto.
     * Diferentemente de um array comum, seu tamanho pode aumentar
     * ou diminuir durante a execução do programa.
     *
     * static:
     * Permite acessar essas variáveis pelos métodos estáticos
     * desta classe sem precisar criar um objeto ProjetoPi.
     */
    static ArrayList<Produto> produtos = new ArrayList<>();

    /*
     * SCANNER:
     * Responsável por receber os dados digitados pelo usuário.
     *
     * Como ele é static, todos os métodos desta classe
     * podem utilizar o mesmo Scanner.
     */
    static Scanner entrada = new Scanner(System.in);


    // MÉTODO PRINCIPAL: PONTO DE PARTIDA DO PROGRAMA
    public static void main(String[] args) {

        // Guarda a opção escolhida pelo usuário no menu.
        int escolha;

        /*
         * DO-WHILE:
         * Executa o menu pelo menos uma vez.
         * Depois, verifica se o usuário escolheu sair.
         */
        do {

            // Exibe o cabeçalho e a data atual.
            telaInicio();

            // Opções disponíveis no menu principal.
            System.out.println("\n[1] Dashboard");
            System.out.println("[2] Gerenciamento de produtos");
            System.out.println("[3] Exportar CSV");
            System.out.println("[0] Sair");

            System.out.print("\nEscolha: ");

            // Recebe a opção digitada pelo usuário.
            escolha = lerOpcao();

            /*
             * SWITCH:
             * Analisa o valor de escolha e executa
             * o bloco correspondente.
             */
            switch (escolha) {

                case 1:
                    // Abre o painel de informações do estoque.
                    telaDashboard();
                    break;

                case 2:
                    // Abre o menu de gerenciamento de produtos.
                    telaMenuProdutos();
                    break;

                case 3:
                exportarCSV();
                break;

                case 0:
                    // Encerra o funcionamento do menu.
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    // Executado quando a opção não corresponde às anteriores.
                    System.out.println("Opção inválida!");
            }

        /*
         * Enquanto a opção for diferente de zero,
         * o menu principal continuará sendo exibido.
         */
        } while (escolha != 0);

        // Fecha o Scanner quando o programa termina.
        entrada.close();
    }


    // LER OPÇÕES DOS MENUS
    public static int lerOpcao() {

        /*
         * HASNEXTINT:
         * Verifica se a próxima entrada pode ser interpretada como inteiro.
         *
         * Enquanto o usuário digitar algo que não seja inteiro,
         * o programa solicita uma nova entrada.
         */
        while (!entrada.hasNextInt()) {

            System.out.println("Digite apenas números!");

            /*
             * NEXTLINE:
             * Consome a entrada inválida para que ela não
             * continue sendo lida nas próximas tentativas.
             */
            entrada.nextLine();

            System.out.print("Escolha novamente: ");
        }

        // Lê o número digitado.
        int escolha = entrada.nextInt();

        /*
         * Consome a quebra de linha deixada pelo nextInt().
         * Isso evita problemas nas próximas leituras com nextLine().
         */
        entrada.nextLine();

        return escolha;
    }


    // TELA INICIAL
    public static void telaInicio() {

        /*
         * LOCALDATE:
         * Obtém a data atual do computador.
         */
        LocalDate dataAtual = LocalDate.now();

        /*
         * DATETIMEFORMATTER:
         * Define como a data será apresentada.
         *
         * dd = dia
         * MM = mês
         * yyyy = ano
         */
        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Monta o cabeçalho do sistema.
        System.out.println("\n======================================");
        System.out.println("       SISTEMA DE GERENCIAMENTO");
        System.out.println("======================================");

        // Exibe a data formatada.
        System.out.println("Data: " + dataAtual.format(formato));
    }


    // DASHBOARD
    public static void telaDashboard() {

        /*
         * SIZE:
         * Retorna a quantidade de objetos cadastrados na ArrayList.
         */
        int produtosCadastrados = produtos.size();

        // Variáveis utilizadas para armazenar os totais do estoque.
        int quantidadeTotal = 0;
        int produtosDisponiveis = 0;
        int estoqueBaixo = 0;
        int estoqueVazio = 0;

        // Variáveis utilizadas para os valores financeiros e tributários.
        double valorTotalEstoque = 0;
        double II_total = 0;
        double IPI_total = 0;

        /*
         * FOR-EACH:
         * Percorre todos os objetos Produto armazenados na ArrayList.
         *
         * Em cada repetição, a variável p representa um produto.
         */
        for (Produto p : produtos) {

            // Soma as unidades do produto ao total do estoque.
            quantidadeTotal += p.quantidade;

            /*
             * Calcula o valor de aquisição de todas as unidades
             * daquele produto.
             *
             * Exemplo:
             * 5 unidades x R$ 100 = R$ 500.
             */
            valorTotalEstoque += p.preco * p.quantidade;

            /*
             * Calcula os impostos unitários do produto e multiplica
             * pela quantidade existente no estoque.
             */
            II_total += p.tributacao.calcularII(p.preco) * p.quantidade;
            IPI_total += p.tributacao.calcularIPI(p.preco) * p.quantidade;

            // Verifica se o produto possui alguma unidade disponível.
            if (p.quantidade > 0) {
                produtosDisponiveis++;
            }

            /*
             * Considera estoque baixo quando existem
             * entre 1 e 5 unidades do produto.
             */
            if (p.quantidade > 0 && p.quantidade <= 5) {
                estoqueBaixo++;
            }

            // Identifica produtos cadastrados sem unidades em estoque.
            if (p.quantidade == 0) {
                estoqueVazio++;
            }
        }

        // Soma os valores estimados de II e IPI.
        double totalEstimado = II_total + IPI_total;

        // Exibe os indicadores calculados.
        System.out.println("\n========== DASHBOARD ==========");
        System.out.println("Produtos cadastrados: " + produtosCadastrados);
        System.out.println("Unidades em estoque: " + quantidadeTotal);
        System.out.println("Produtos disponíveis: " + produtosDisponiveis);
        System.out.println("Estoque baixo: " + estoqueBaixo);
        System.out.println("Estoque vazio: " + estoqueVazio);

        /*
         * PRINTF:
         * Permite formatar valores numéricos.
         *
         * %.2f = número decimal com duas casas.
         * %n = quebra de linha.
         */
        System.out.printf("Valor de aquisição do estoque: R$ %.2f%n", valorTotalEstoque);
        System.out.printf("II estimado: R$ %.2f%n", II_total);
        System.out.printf("IPI estimado: R$ %.2f%n", IPI_total);
        System.out.printf("Total de impostos: R$ %.2f%n", totalEstimado);

        //alertas de estoque
        verificarAlertas();
    }


    // MENU DE PRODUTOS
    public static void telaMenuProdutos() {

        int escolha;

        /*
         * Este menu também utiliza DO-WHILE.
         * Assim, o usuário pode executar várias operações
         * antes de voltar ao menu principal.
         */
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

            // Direciona o usuário para a funcionalidade escolhida.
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

        /*
         * TRIM:
         * Remove espaços em branco no início e no final do texto.
         *
         * TOLOWERCASE:
         * Transforma as letras em minúsculas.
         *
         * Isso permite comparar categorias sem depender
         * de espaços extras ou letras maiúsculas.
         */
        switch (categoria.trim().toLowerCase()) {

            /*
             * Cada CASE associa uma categoria a um objeto Tributacao.
             *
             * Os parâmetros do construtor são:
             * NCM, alíquota de II e alíquota de IPI.
             *
             * As alíquotas são armazenadas em formato decimal:
             * 10,8% = 0.108
             * 15% = 0.15
             */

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

            /*
             * Se nenhuma categoria corresponder aos CASES,
             * retorna null.
             */
            default:
                return null;
        }
    }


    // CADASTRAR PRODUTO
    public static void cadastrarProduto() {

        System.out.println("\n===== CADASTRAR PRODUTO =====");

        // Recebe o nome do produto.
        System.out.print("Nome do produto: ");
        String nome = entrada.nextLine();

        /*
         * TRIM().ISEMPTY():
         * Verifica se o texto está vazio ou contém apenas espaços.
         */
        while (nome.trim().isEmpty()) {

            System.out.println("O nome não pode ficar vazio!");
            System.out.print("Digite novamente: ");

            nome = entrada.nextLine();
        }

        // Apresenta as categorias aceitas pelo sistema.
        System.out.println("\nCategorias disponíveis:");
        System.out.println("Placa mãe | Memória RAM | SSD | HD");
        System.out.println("Gabinete com fonte | Cooler | Fonte | Processador");

        System.out.print("\nCategoria: ");
        String categoria = entrada.nextLine();

        /*
         * Chama definirTributacao() para obter os dados tributários
         * correspondentes à categoria informada.
         */
        Tributacao tributacao = definirTributacao(categoria);

        /*
         * Se a categoria não existir, definirTributacao()
         * retorna null. O WHILE solicita outra categoria.
         */
        while (tributacao == null) {

            System.out.println("Categoria inválida!");
            System.out.print("Digite novamente: ");

            categoria = entrada.nextLine();

            tributacao = definirTributacao(categoria);
        }

        int quantidade;

        /*
         * WHILE TRUE:
         * Cria um loop que só termina quando uma quantidade válida
         * for informada.
         */
        while (true) {

            System.out.print("Quantidade em estoque: ");

            try {

                // NEXTINT tenta converter a entrada para inteiro.
                quantidade = entrada.nextInt();

                // Impede quantidades negativas.
                if (quantidade < 0) {
                    System.out.println("A quantidade não pode ser negativa!");
                    continue;
                }

                /*
                 * Consome a quebra de linha deixada pelo nextInt()
                 * e encerra o loop com BREAK.
                 */
                entrada.nextLine();
                break;

            } catch (InputMismatchException e) {

                /*
                 * Ocorre quando o usuário digita algo que não pode
                 * ser convertido para inteiro.
                 *
                 * NEXTLINE descarta a entrada inválida.
                 */
                System.out.println("Digite uma quantidade válida!");
                entrada.nextLine();
            }
        }

        double preco;

        // Repete o processo de validação para o preço.
        while (true) {

            System.out.print("Valor de aquisição: R$ ");

            try {

                // Lê o valor de aquisição como número decimal.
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

        /*
         * NEW PRODUTO:
         * Cria um novo objeto Produto.
         *
         * Os dados informados são enviados ao construtor
         * da classe Produto.
         */
        Produto novoProduto = new Produto(
            nome, categoria, quantidade, preco, tributacao
        );

        /*
         * ADD:
         * Adiciona o objeto recém-criado à ArrayList.
         *
         * A partir daqui, o produto fica disponível para
         * listagem, busca, alteração e exclusão.
         */
        produtos.add(novoProduto);

        System.out.println("\nProduto cadastrado com sucesso!");
    }


    // LISTAR PRODUTOS
    public static void listarProdutos() {

        System.out.println("\n===== LISTA DE PRODUTOS =====");

        /*
         * ISEMPTY:
         * Verifica se a ArrayList está vazia.
         *
         * RETURN encerra o método para evitar que o restante
         * do código tente listar produtos inexistentes.
         */
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }

        // Percorre todos os produtos cadastrados.
        for (Produto p : produtos) {

            /*
             * Calcula os impostos e os valores unitários
             * utilizando os métodos da classe Tributacao.
             */
            double valorII = p.tributacao.calcularII(p.preco);
            double valorIPI = p.tributacao.calcularIPI(p.preco);

            // Soma aquisição, II e IPI.
            double custoTotal = p.tributacao.calcularCustoTotal(p.preco);

            /*
             * Calcula o preço de venda aplicando margem de 30%
             * sobre o custo total.
             */
            double precoVenda = p.tributacao.calcularPrecoVenda(custoTotal, 30);

            System.out.println("\n------------------------------");
            System.out.println("Nome: " + p.nome);
            System.out.println("Categoria: " + p.categoria);
            System.out.println("NCM: " + p.tributacao.ncm);
            System.out.println("Quantidade: " + p.quantidade);

            // Exibe os valores com duas casas decimais.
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

        /*
         * FLAG:
         * Variável booleana que indica se o produto foi encontrado.
         *
         * Começa como false e muda para true quando encontra
         * um produto correspondente.
         */
        boolean encontrado = false;

        // Percorre a lista procurando pelo nome informado.
        for (Produto p : produtos) {

            /*
             * EQUALSIGNORECASE:
             * Compara textos sem diferenciar letras maiúsculas
             * de minúsculas.
             */
            if (p.nome.equalsIgnoreCase(nomeBusca)) {

                // Calcula os valores tributários do produto.
                double valorII = p.tributacao.calcularII(p.preco);
                double valorIPI = p.tributacao.calcularIPI(p.preco);
                double custoTotal = p.tributacao.calcularCustoTotal(p.preco);
                double precoVenda = p.tributacao.calcularPrecoVenda(custoTotal, 30);

                // Exibe as informações encontradas.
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

                // Indica que o produto foi encontrado.
                encontrado = true;

                // Encerra a busca após encontrar o produto.
                break;
            }
        }

        // Se nenhum produto correspondeu ao nome, informa ao usuário.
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

        // Procura o produto na ArrayList.
        for (Produto p : produtos) {

            if (p.nome.equalsIgnoreCase(nomeExcluir)) {

                // Exibe alguns dados para confirmar a identificação.
                System.out.println("\nProduto encontrado!");
                System.out.println("Nome: " + p.nome);
                System.out.println("Categoria: " + p.categoria);
                System.out.println("Quantidade: " + p.quantidade);

                // Solicita confirmação antes de excluir.
                System.out.print("\nDeseja realmente excluir? (S/N): ");
                String confirmacao = entrada.nextLine();

                /*
                 * Se a resposta for S, remove o objeto da ArrayList.
                 * Caso contrário, mantém o produto cadastrado.
                 */
                if (confirmacao.equalsIgnoreCase("S")) {

                    produtos.remove(p);

                    System.out.println("Produto excluído com sucesso!");

                } else {

                    System.out.println("Exclusão cancelada.");
                }

                encontrado = true;

                // Encerra a busca após encontrar o produto.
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

        /*
         * Inicialmente recebe null porque ainda não encontramos
         * nenhum produto correspondente.
         */
        Produto produtoEncontrado = null;

        // Percorre a lista procurando o produto.
        for (Produto p : produtos) {

            if (p.nome.equalsIgnoreCase(nomeBusca)) {

                // Guarda a referência do objeto encontrado.
                produtoEncontrado = p;

                break;
            }
        }

        /*
         * Se continuar null, significa que a busca não encontrou
         * nenhum produto.
         */
        if (produtoEncontrado == null) {

            System.out.println("Produto não encontrado.");

            // Encerra o método.
            return;
        }

        // Exibe os dados atuais antes da alteração.
        System.out.println("\nProduto encontrado!");
        System.out.println("Nome: " + produtoEncontrado.nome);
        System.out.println("Categoria: " + produtoEncontrado.categoria);
        System.out.println("Quantidade: " + produtoEncontrado.quantidade);
        System.out.printf("Preço: R$ %.2f%n", produtoEncontrado.preco);

        // Menu de campos que podem ser modificados.
        System.out.println("\nO que deseja alterar?");
        System.out.println("[1] Nome");
        System.out.println("[2] Categoria");
        System.out.println("[3] Quantidade");
        System.out.println("[4] Preço");
        System.out.println("[0] Cancelar");

        System.out.print("Escolha: ");
        int escolha = lerOpcao();

        // Executa a alteração correspondente.
        switch (escolha) {

            case 1:

                // Recebe o novo nome.
                System.out.print("Novo nome: ");
                String novoNome = entrada.nextLine();

                // Impede que o nome seja vazio.
                if (novoNome.trim().isEmpty()) {
                    System.out.println("Nome inválido!");
                    return;
                }

                /*
                 * Como produtoEncontrado guarda uma referência
                 * ao objeto original, alterar seu atributo
                 * modifica o produto dentro da ArrayList.
                 */
                produtoEncontrado.nome = novoNome;

                break;


            case 2:

                // Recebe a nova categoria.
                System.out.print("Nova categoria: ");
                String novaCategoria = entrada.nextLine();

                if (novaCategoria.trim().isEmpty()) {
                    System.out.println("Categoria inválida!");
                    return;
                }

                /*
                 * Obtém os dados tributários da nova categoria.
                 * Se ela não for reconhecida, retorna null.
                 */
                Tributacao novaTributacao = definirTributacao(novaCategoria);

                if (novaTributacao == null) {
                    System.out.println("Categoria sem tributação cadastrada!");
                    return;
                }

                /*
                 * Atualiza tanto a categoria quanto o objeto
                 * de tributação associado ao produto.
                 *
                 * Isso é importante porque categorias diferentes
                 * podem ter NCMs e alíquotas diferentes.
                 */
                produtoEncontrado.categoria = novaCategoria;
                produtoEncontrado.tributacao = novaTributacao;

                break;


            case 3:

                int novaQuantidade;

                // Solicita uma quantidade inteira válida.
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

                // Atualiza a quantidade do produto.
                produtoEncontrado.quantidade = novaQuantidade;

                break;


            case 4:

                double novoPreco;

                // Solicita um novo preço de aquisição.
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

                // Atualiza o preço de aquisição do produto.
                produtoEncontrado.preco = novoPreco;

                break;


            case 0:

                // Encerra o método sem modificar o produto.
                System.out.println("Alteração cancelada.");
                return;


            default:

                // Impede a execução de uma opção inexistente.
                System.out.println("Opção inválida!");
                return;
        }

        // Informa que a alteração foi concluída.
        System.out.println("Produto alterado com sucesso!");
    }


public static void exportarCSV() {

    // Verifica se existem produtos cadastrados.
    if (produtos.isEmpty()) {
        System.out.println("Nenhum produto cadastrado para exportar.");
        return;
    }

    // Nome do arquivo que será criado.
    String arquivo = "estoque.csv";

    /*
     * TRY-WITH-RESOURCES:
     * Abre o arquivo para escrita e fecha automaticamente
     * quando o bloco termina, mesmo se ocorrer um erro.
     */
    try (FileWriter escritor = new FileWriter(arquivo)) {

        // Escreve o cabeçalho das colunas.
        escritor.write("Nome;Categoria;NCM;Quantidade;Aquisicao;II;IPI;Custo Total;Preco de Venda\n");

        // Percorre todos os produtos cadastrados.
        for (Produto p : produtos) {

            // Calcula os valores tributários.
            double valorII = p.tributacao.calcularII(p.preco);
            double valorIPI = p.tributacao.calcularIPI(p.preco);

            double custoTotal = p.tributacao.calcularCustoTotal(p.preco);

            double precoVenda = p.tributacao.calcularPrecoVenda(custoTotal, 30);

            /*
             * MONTA A LINHA DO CSV:
             * Cada informação corresponde a uma coluna.
             *
             * O ponto e vírgula separa as colunas.
             * O replace troca ponto decimal por vírgula.
             */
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

            // Escreve a linha no arquivo.
            escritor.write(linha);
        }

        System.out.println("Arquivo CSV exportado com sucesso!");
        System.out.println("Arquivo: " + arquivo);

    } catch (IOException e) {

        // Exibe uma mensagem caso ocorra um erro na gravação.
        System.out.println("Erro ao exportar CSV: " + e.getMessage());
    }
}

public static void verificarAlertas() {

    System.out.println("\n========== ALERTAS DE ESTOQUE ==========");

    boolean existeAlerta = false;

    for (Produto p : produtos) {

        if (p.quantidade == 0) {

            System.out.println("[ESGOTADO] " + p.nome);
            existeAlerta = true;

        } else if (p.quantidade <= 5) {

            System.out.println("[ESTOQUE BAIXO] " + p.nome +
                    " | Quantidade: " + p.quantidade);

            existeAlerta = true;
        }
    }

    if (!existeAlerta) {
        System.out.println("Nenhum alerta de estoque no momento.");
    }

    System.out.println("========================================");
}

}

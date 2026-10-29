import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class ProjetoPi {
    public static void main (String[]args){
        //VARIAVEIS DE TRIBUTAÇÃO
        final double placa_maeII = 0.108;
        final double placa_maeIPI = 0.15;
        final double memoria_ramII = 0.108;
        final double memoria_ramIPI = 0.15;
        final double ssdII = 0.108;
        final double ssdIPI = 0.975;
        final double hdII = 0.72;
        final double hdIPI = 0.65;
        final double gabineteII = 0.108;
        final double gabineteIPI = 0.65;
        final double coolerII = 0.126;
        final double coolerIPI = 0;
        final double fonteII = 0.126;
        final double fonteIPI = 0.975;
        final double processadorII = 0;
        final double processadorIPI = 1.3;

        //VARIAVEIS DE ESTOQUE
        int estoque_placa_mae, estoque_memoria_ram, estoque_ssd, estoque_hd, estoque_gabinete, estoque_cooler, estoque_fonte, estoque_processador,
            estoque_total, produtos_cadastrados, quantidade_total, produtos_disponiveis, estoque_baixo, estoque_vazio;

        double valor_total_estoque, II_estimado, IPI_estimado, total_estimado,II_total, IPI_total, soma_total;

        Scanner entrada = new Scanner(System.in);
        int escolha;
        boolean continuar = true;
        telaInicio();
        do { // ESSE DO É PRA N RESETAR O PROGRAMA EM CASO DE ERRO, PERMITE Q TENTE VARIAS VEZES UMA OPÇÃO ATÉ ACERTAR
            escolha = entrada.nextInt();

            switch (escolha) {
                case 0:
                            System.out.println("Saindo do sistema...");
                    System.exit(0);
                    continuar = false;
                    break;

                case 1:
                    produtos_cadastrados = 0; // quantidade de produtos cadastrados no estoque
                    quantidade_total = 0; // quantidade total de produtos no estoque
                    produtos_disponiveis = 0; //produtos disponiveis no estoque
                    estoque_baixo = 0; // produtos com estoque baixo
                    estoque_vazio = 0; // produtos em falta
                    valor_total_estoque = 0.0; // soma de todos os valores do estoque
                    II_total = 0.0; // II sobre todos os produtos do estoque
                    IPI_total = 0.0;// IPI sobre todos os produtos do estoque
                    total_estimado = II_total + IPI_total;// soma do II e IPI sobre todos os produtos do estoque
                    System.out.println(
        "+====================================================================================================================+\n" +
        "|                                                     DASHBOARD                                                      |\n" +
        "+====================================================================================================================+\n" +
        "                                                                                                                    \n" +
        "                                               RESUMO DO ESTOQUE                                                    \n" +
        "                                                                                                                    \n" +
        "                          Produtos cadastrados: " + produtos_cadastrados + "              Quantidade total: " + quantidade_total + "   \n" +
        "                          Valor total do estoque: R$ " + valor_total_estoque + "      Produtos disponíveis: " + produtos_disponiveis + "                 \n" +
        "                                                                                                                    \n" +
        "+--------------------------------------------------------------------------------------------------------------------+\n" +
        "                                                                                                                    \n" +
        "                                                       ALERTAS                                                      \n" +
        "                                                                                                                    \n" +
        "                        Produtos com estoque baixo: " + estoque_baixo + "          Produtos sem estoque: " + estoque_vazio + "       \n" +
        "                                                                                                                    \n" +
        "+--------------------------------------------------------------------------------------------------------------------+\n" +
        "                                                                                                                    \n" +
        "                                                     TRIBUTAÇÃO                                                     \n" +
        "                                                                                                                    \n" +
        "                           II total: R$ " + II_total + "              IPI total: R$ " + IPI_total + "                                     \n" +
        "                                          Total estimado: R$ " + total_estimado + "                                               \n" +
        "                                                                                                                    \n" +
        "+--------------------------------------------------------------------------------------------------------------------+\n" +
        "                                                                                                                    \n" +
        "                                           [0] Voltar ao menu principal                                             \n" +
        "                                                                                                                    \n" +
        "+====================================================================================================================+"
);
                int voltar = entrada.nextInt();
                switch (voltar){
                    case 0: telaInicio();break;
                    default: System.out.println("PERMANECENDO");
                    break;}
                    break;
                case 2:
                    //tela listar
                
                    break;

                case 3:
                    telaCadastrar();
                    continuar = false;
                    break;

                case 4:
                    telaBuscar();
                    continuar = false;
                    break;

                case 5:
                    telaAlterar();
                    continuar = false;
                    break;

                case 6:
                    telaExcluir();
                    continuar = false;
                    break;

                case 7:
                    telaMovimentar();
                    continuar = false;
                    break;

                case 8:
                    telaAlerta();
                    continuar = false;
                    break;

                case 9:
                    telaCSV();
                    continuar = false;
                    break;

                default:
                    System.out.println("ERRO! DIGITE UMA OPÇÃO DA TABELA!");
            }
        }while (continuar);
    }


    //TELAS
      static void telaInicio(){
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        System.out.println("+====================================================================================================================+\n" +
                "| ▄█████ ██ ▄█████ ██████ ██████ ██▄  ▄██ ▄████▄   ████▄  ██████   ██████ ▄█████ ██████ ▄████▄ ▄█████▄ ██  ██ ██████ |\n" +
                "| ▀▀▀▄▄▄ ██ ▀▀▀▄▄▄   ██   ██▄▄   ██ ▀▀ ██ ██▄▄██   ██  ██ ██▄▄     ██▄▄   ▀▀▀▄▄▄   ██   ██  ██ ██ ▄ ██ ██  ██ ██▄▄   |\n" +
                "| █████▀ ██ █████▀   ██   ██▄▄▄▄ ██    ██ ██  ██   ████▀  ██▄▄▄▄   ██▄▄▄▄ █████▀   ██   ▀████▀ ▀█████▀ ▀████▀ ██▄▄▄▄ |\n" +
                "+====================================================================================================================+\n" +
                "| Início                                                                                                   " + data + "|\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "|   [1] Dashboard                                                                                                    |\n" +
                "|   [2] Listar produtos                                                                                              |\n" +
                "|   [3] Cadastrar produtos                                                                                           |\n" +
                "|   [4] Buscar Produto                                                                                               |\n" +
                "|   [5] Alterar produto                                                                                              |\n" +
                "|   [6] Excluir produto                                                                                              |\n" +
                "|   [7] Movimentar estoque (entrada/ saida)                                                                          |\n" +
                "|   [8] Alerta de estoque                                                                                            |\n" +
                "|   [9] Exportar CSV                                                                                                 |\n" +
                "|                                                                                                                    |\n" +
                "|   [0] Sair                                                                                                         |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                " Escolha uma opção: ");


    } // TELA INICIAL ONDE TEM AS OPÇÕES

    /*static void telaDashboard(){ // inutilizado
        System.out.println( "+====================================================================================================================+\n" +
                            "|                                                       DASHBOARD                                                    |\n" +
                            "+====================================================================================================================+\n" +
                            "|                                                                                                                    |\n" +
                            "| RESUMO DO ESTOQUE                                                                                                  |\n" +
                            "|                                                                                                                    |\n" +
                            "| Produtos cadastrados: " + produtos_cadastrados + " Quantidade total: 157                                                                     |\n" +
                            "| Valor total do estoque: R$ 48.750,00 Produtos disponíveis: 27                                                      |\n" +
                            "|                                                                                                                    |\n" +
                            "+--------------------------------------------------------------------------------------------------------------------+\n" +
                            "|                                                                                                                    |\n" +
                            "| ALERTAS                                                                                                            |\n" +
                            "|                                                                                                                    |\n" +
                            "| Produtos com estoque baixo: 5 Produtos sem estoque: 2                                                              |\n" +
                            "|                                                                                                                    |\n" +
                            "+--------------------------------------------------------------------------------------------------------------------+\n" +
                            "|                                                                                                                    |\n" +
                            "| TRIBUTAÇÃO                                                                                                         |\n" +
                            "|                                                                                                                    |\n" +
                            "| II estimado: R$ 3.420,00 IPI estimado: R$ 2.180,00                                                                 |\n" +
                            "| Total estimado: R$ 5.600,00                                                                                        |\n" +
                            "|                                                                                                                    |\n" +
                            "+--------------------------------------------------------------------------------------------------------------------+\n" +
                            "|                                                                                                                    |\n" +
                            "| [0] Voltar ao menu principal                                                                                       |\n" +
                            "|                                                                                                                    |\n" +
                            "+====================================================================================================================+" );
                Scanner entrada = new Scanner(System.in);
                int voltar = entrada.nextInt();
                switch (voltar){
                    case 0: telaInicio();break;
                    default: System.out.println("PERMANECENDO");
                }
    }
*/
    static void telaListar() {
        System.out.println("listar");
    }

    static void telaCadastrar() {
        System.out.println("cadastrar");
    }

    static void telaBuscar() {
        System.out.println("Buscar");
    }

    static void telaAlterar() {
        System.out.println("Alterar");
    }

    static void telaMovimentar() {
        System.out.println("Movimentar");
    }

    static void telaAlerta() {
        System.out.println("Alerta");
    }

    static void telaCSV() {
        System.out.println("Exportar CSV");
    }

    static void telaSair() {
        System.out.println("Saindo do sistema...");
        System.exit(0);
    }

    static void telaExcluir(){
        System.out.println("Excluir");
    }
}

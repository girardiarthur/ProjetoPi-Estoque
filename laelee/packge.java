package laelee;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class packge {
    public static void main (String[]args){
        Scanner entrada = new Scanner(System.in);
        int escolha;
        boolean continuar = true;
        telaInicio();
        do { // ESSE DO É PRA N RESETAR O PROGRAMA EM CASO DE ERRO, PERMITE Q TENTE VARIAS VEZES UMA OPÇÃO ATÉ ACERTAR
            escolha = entrada.nextInt();

            switch (escolha) {
                case 0:
                    telaSair();
                    continuar = false;
                    break;

                case 1:
                    telaDashboard();
                    continuar = false;
                    break;

                case 2:
                    telaListar();
                    continuar = false;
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

    static void telaDashboard(){
        System.out.println( "+====================================================================================================================+\n" +
                            "|                                                       DASHBOARD                                                    |\n" +
                            "+====================================================================================================================+\n" +
                            "|                                                                                                                    |\n" +
                            "| RESUMO DO ESTOQUE                                                                                                  |\n" +
                            "|                                                                                                                    |\n" +
                            "| Produtos cadastrados: 32 Quantidade total: 157                                                                     |\n" +
                            "| Valor total do estoque: R$ 48.750,00 Produtos disponíveis: 27                                                      |\n" +
                            "|                                                                                                                    |\n" +
                            "+--------------------------------------------------------------------------------------------------------------------+\n" +
                            "|                                                                                                                    |\n" +
                            "| MOVIMENTAÇÕES                                                                                                      |\n" +
                            "|                                                                                                                    |\n" +
                            "| Entradas hoje: 12 Saídas hoje: 8                                                                                   |\n" +
                            "| Entradas no mês: 47 Saídas no mês: 31                                                                              |\n" +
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


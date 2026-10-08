package laelee;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class teste {
    public static void main (String[]args){
        Scanner entrada = new Scanner(System.in);
        int escolha;
        telaInicio();
        do { // ESSE DO É PRA N RESETAR O PROGRAMA EM CASO DE ERRO, PERMITE Q TENTE VARIAS VEZES UMA OPÇÃO ATÉ ACERTAR
            escolha = entrada.nextInt();

            switch (escolha) {
                case 0:
                    telaSair();
                    break;

                case 1:
                    telaDashboard();
                    break;

                case 2:
                    telaListar();
                    break;

                case 3:
                    telaCadastrar();
                    break;

                case 4:
                    telaBuscar();
                    break;

                case 5:
                    telaAlterar();
                    break;

                case 6:
                    telaExcluir();
                    break;

                case 7:
                    telaMovimentar();
                    break;

                case 8:
                    telaAlerta();
                    break;

                case 9:
                    telaCSV();
                    break;

                default:
                    System.out.println("ERRO! DIGITE UMA OPÇÃO DA TABELA!");
            }
        }while (escolha != 0);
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
        System.out.println("DASHBOARD");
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
        System.out.println("DASHBOARD");
    }

    static void telaExcluir(){
        System.out.println("Excluir");
    }

}


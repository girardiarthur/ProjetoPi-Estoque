import java.util.Scanner;

public class telaListar {
    public static void telaListar(){
        Scanner entrada = new Scanner(System.in);
         System.out.println(
        "+====================================================================================================================+\n" +
        "|                                                 GERENCIAMENTO DE PRODUTOS                                          |\n" +
        "+====================================================================================================================+\n" +
        "|                                                                                                                    |\n" +
        "|                                                  MENU DE PRODUTOS                                                  |\n" +
        "|                                                                                                                    |\n" +
        "|                                                                                                                    |\n" +
        "|                                               [1] LISTAR PRODUTOS                                                  |\n" +
        "|                                                                                                                    |\n" +
        "|                                               [2] CADASTRAR PRODUTO                                                |\n" +
        "|                                                                                                                    |\n" +
        "|                                               [3] BUSCAR PRODUTO                                                   |\n" +
        "|                                                                                                                    |\n" +
        "|                                               [4] EXCLUIR PRODUTO                                                  |\n" +
        "|                                                                                                                    |\n" +
        "|                                                                                                                    |\n" +
        "+--------------------------------------------------------------------------------------------------------------------+\n" +
        "|                                                                                                                    |\n" +
        "|                                           [0] VOLTAR AO MENU PRINCIPAL                                             |\n" +
        "|                                                                                                                    |\n" +
        "+====================================================================================================================+"
);
                int opcao_produto = entrada.nextInt();
                switch (opcao_produto){

                    case 0: telaInicio();
                    break;
                    default: System.out.println("PERMANECENDO");
                    break;
                    case 1:
                        System.out.println("listar");
                        break;

                    case 2:
                        System.out.println("cadastrar");
                        break;

                    case 3:
                        System.out.println("buscar");
                        break;

                    case 4:
                        System.out.println("excluir");
                        break;    }
                    
    }
    
}

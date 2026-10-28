import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ProjetoPiTelas {
        static Scanner entrada = new Scanner(System.in);

    public static void main (String[]args){
        // entrada scanner compartilhado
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
        } while (continuar);
    }


    // ======================================================================
    // TELAS DA INTERFACE (ASCII ART - LARGURA 118 CARACTERES)
    // ======================================================================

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
                // entrada scanner compartilhado
                int voltar = entrada.nextInt();
                switch (voltar){
                    case 0: telaInicio();break;
                    default: System.out.println("PERMANECENDO");
                }
    }

    static void telaListar() {
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(
                "+====================================================================================================================+\n" +
                "|                                                  LISTAR PRODUTOS                                                   |\n" +
                "+====================================================================================================================+\n" +
                "| Início > Listar Produtos                                                                                 " + data + "|\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| CATÁLOGO GERAL DE PRODUTOS CADASTRADOS                                                                             |\n" +
                "|                                                                                                                    |\n" +
                "| ID | PRODUTO                        | CATEGORIA      | NCM         | QTD    | CUSTO (R$)  | PREÇO FINAL | STATUS   |\n" +
                "+----+--------------------------------+----------------+-------------+--------+-------------+-------------+----------+\n" +
                "| 01 | AMD Ryzen 5 5600 3.5GHz 6-C    | Processador    | 8542.31.10  |  12 un |   R$ 750,00 |   R$ 975,00 | [OK]     |\n" +
                "| 02 | Placa-Mãe B550M Aorus Elite    | Placa-mãe      | 8473.30.41  |   4 un |   R$ 680,00 | R$ 1.026,80 | [BAIXO]  |\n" +
                "| 03 | Memória RAM Fury 16GB DDR4     | Memória RAM    | 8473.30.42  |  25 un |   R$ 210,00 |   R$ 317,10 | [OK]     |\n" +
                "| 04 | SSD NVMe Kingston 1TB M.2      | SSD            | 8471.70.40  |  18 un |   R$ 390,00 |   R$ 575,25 | [OK]     |\n" +
                "| 05 | HD Seagate Barracuda 2TB       | HD             | 8471.70.10  |   0 un |   R$ 420,00 |   R$ 596,40 | [ZERADO] |\n" +
                "| 06 | Fonte Corsair CV650 650W 80P   | Fonte          | 8504.40.90  |   9 un |   R$ 330,00 |   R$ 498,30 | [OK]     |\n" +
                "| 07 | Cooler Fan 120mm ARGB Duplo    | Cooler         | 8414.59.90  |  30 un |    R$ 95,00 |   R$ 133,00 | [OK]     |\n" +
                "| 08 | Gabinete ATX Mid-Tower RGB     | Gabinete       | 8473.30.11  |  15 un |   R$ 240,00 |   R$ 348,00 | [OK]     |\n" +
                "+----+--------------------------------+----------------+-------------+--------+-------------+-------------+----------+\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| RESUMO DO ESTOQUE LISTADO                                                                                          |\n" +
                "|                                                                                                                    |\n" +
                "| Total de itens listados: 8 produtos cadastrados                 Volume físico total: 113 unidades em estoque       |\n" +
                "| Custo total acumulado: R$ 38.450,00                             Patrimônio projetado (venda): R$ 56.432,50         |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| Legenda: [OK] Estoque Regular   |   [BAIXO] Abaixo do Mínimo de Segurança   |   [ZERADO] Produto Esgotado          |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| [0] Voltar ao menu principal                                                                                       |\n" +
                "|                                                                                                                    |\n" +
                "+====================================================================================================================+");
        // entrada scanner compartilhado
        int voltar = entrada.nextInt();
        switch (voltar){
            case 0: telaInicio(); break;
            default: System.out.println("PERMANECENDO");
        }
    }


    static void telaCadastrar() {
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(
                "+====================================================================================================================+\n" +
                "|                                                 CADASTRAR PRODUTO                                                  |\n" +
                "+====================================================================================================================+\n" +
                "| Início > Cadastrar Produto                                                                               " + data + "|\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| IDENTIFICAÇÃO DO PRODUTO                                                                                           |\n" +
                "|                                                                                                                    |\n" +
                "| Nome do Produto:  [ Digite a descrição completa do produto...                                          ]           |\n" +
                "|                                                                                                                    |\n" +
                "| Categorias e Alíquotas Fiscais (NCM / II / IPI):                                                                   |\n" +
                "|  [1] Placa-mãe (NCM 8473.30.41 - II: 10,8% | IPI: 15,0%)   [5] Gabinete    (NCM 8473.30.11 - II: 10,8% | IPI: 6,5%)|\n" +
                "|  [2] RAM       (NCM 8473.30.42 - II: 10,8% | IPI: 15,0%)   [6] Cooler      (NCM 8414.59.90 - II: 12,6% | IPI: 0,0%)|\n" +
                "|  [3] SSD       (NCM 8471.70.40 - II: 10,8% | IPI: 9,75%)  [7] Fonte       (NCM 8504.40.90 - II: 12,6% | IPI: 9,75%)|\n" +
                "|  [4] HD        (NCM 8471.70.10 - II: 7,2%  | IPI: 9,75%)   [8] Processador (NCM 8542.31.10 - II: 0,0%  | IPI: 1,3%)|\n" +
                "|                                                                                                                    |\n" +
                "| Selecione a Categoria: [ 1 a 8 ]                                                                                   |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| QUANTIDADE E VALORES BASE                                                                                          |\n" +
                "|                                                                                                                    |\n" +
                "| Quantidade Inicial:          [ 0   ] unidades         Estoque Mínimo para Alerta: [ 5   ] unidades                 |\n" +
                "| Preço de Custo Unitário:  R$ [ 0,00        ]          Alíquotas Fixas: PIS/COFINS (9,25%) e ICMS (18,00%)          |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| SIMULAÇÃO DE PREÇO FINAL COM TRIBUTOS                                                                              |\n" +
                "|                                                                                                                    |\n" +
                "| Custo Base: R$ 0,00  +  Impostos Estimados: R$ 0,00  ===>  Preço Final Unitário: R$ 0,00                           |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| [1] Salvar Cadastro       [2] Limpar Formulário       [0] Voltar ao menu principal                                 |\n" +
                "|                                                                                                                    |\n" +
                "+====================================================================================================================+");
        // entrada scanner compartilhado
        int voltar = entrada.nextInt();
        switch (voltar){
            case 0: telaInicio(); break;
            default: System.out.println("PERMANECENDO");
        }
    }


    static void telaBuscar() {
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(
                "+====================================================================================================================+\n" +
                "|                                                   BUSCAR PRODUTO                                                   |\n" +
                "+====================================================================================================================+\n" +
                "| Início > Buscar Produto                                                                                  " + data + "|\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| PARÂMETROS DE PESQUISA                                                                                             |\n" +
                "|                                                                                                                    |\n" +
                "| Digite o termo de busca (Nome, Categoria ou ID): [ SSD __________________________________________________ ]        |\n" +
                "| Tipo de filtro selecionado: [1] Nome [X]    [2] Categoria [ ]    [3] Código ID [ ]                                 |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| RESULTADO DA BUSCA: 1 PRODUTO ENCONTRADO                                                                           |\n" +
                "|                                                                                                                    |\n" +
                "| ID: 004  | Nome: SSD NVMe Kingston 1TB M.2                   | Categoria: SSD             | NCM: 8471.70.40        |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| DETALHAMENTO DE ESTOQUE E TRIBUTOS                                                                                 |\n" +
                "|                                                                                                                    |\n" +
                "| Quantidade em Estoque: 18 unidades (Mínimo: 8 un)               Status: REGULAR [OK]                               |\n" +
                "| Custo Unitário: R$ 390,00                                       Valor Total em Estoque: R$ 10.354,50               |\n" +
                "|                                                                                                                    |\n" +
                "| Composição Tributária:                                                                                             |\n" +
                "|  (+) Imposto de Importação (II - 10,80%):    R$ 42,12                                                              |\n" +
                "|  (+) IPI Industrialização (9,75%):           R$ 42,13                                                              |\n" +
                "|  (+) PIS / COFINS Geral (9,25%):             R$ 43,87                                                              |\n" +
                "|  (+) ICMS Operação Própria (18,00%):         R$ 85,37                                                              |\n" +
                "|  (=) Carga Tributária Total Unitária:        R$ 213,49                                                             |\n" +
                "|                                                                                                                    |\n" +
                "| PREÇO FINAL SUGERIDO (UNIDADE):               R$ 575,25                                                            |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| [1] Nova Pesquisa       [2] Alterar este Produto       [0] Voltar ao menu principal                                |\n" +
                "|                                                                                                                    |\n" +
                "+====================================================================================================================+");
        // entrada scanner compartilhado
        int voltar = entrada.nextInt();
        switch (voltar){
            case 0: telaInicio(); break;
            default: System.out.println("PERMANECENDO");
        }
    }


    static void telaAlterar() {
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(
                "+====================================================================================================================+\n" +
                "|                                                  ALTERAR PRODUTO                                                   |\n" +
                "+====================================================================================================================+\n" +
                "| Início > Alterar Produto                                                                                 " + data + "|\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| LOCALIZAÇÃO DO PRODUTO                                                                                             |\n" +
                "|                                                                                                                    |\n" +
                "| Digite o ID do produto a alterar: [ 002 ]                                                                          |\n" +
                "| Produto selecionado: Placa-Mãe B550M Aorus Elite                                                                   |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| CAMPOS MODIFICÁVEIS (Deixe em branco para manter o valor atual)                                                    |\n" +
                "|                                                                                                                    |\n" +
                "| [1] Nome:             Placa-Mãe B550M Aorus Elite             -> [ ______________________________________________ ]|\n" +
                "| [2] Categoria:        Placa-mãe (NCM: 8473.30.41)             -> [ ______________________________________________ ]|\n" +
                "| [3] Preço de Custo:   R$ 680,00                               -> [ R$ ___________________________________________ ]|\n" +
                "| [4] Estoque Mínimo:   5 unidades (Atual em Estoque: 4 un)     -> [ _______ unidades                               ]|\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| IMPACTO FISCAL E PREÇO FINAL                                                                                       |\n" +
                "|                                                                                                                    |\n" +
                "| A alteração do valor de custo recalcula automaticamente: II (10,8%), IPI (15,0%), PIS/COFINS (9,25%),              |\n" +
                "| ICMS (18,0%) e o preço final de venda ao consumidor.                                                               |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| [1] Salvar Alterações       [2] Selecionar Outro ID       [0] Voltar ao menu principal                             |\n" +
                "|                                                                                                                    |\n" +
                "+====================================================================================================================+");
        // entrada scanner compartilhado
        int voltar = entrada.nextInt();
        switch (voltar){
            case 0: telaInicio(); break;
            default: System.out.println("PERMANECENDO");
        }
    }


    static void telaExcluir() {
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(
                "+====================================================================================================================+\n" +
                "|                                                  EXCLUIR PRODUTO                                                   |\n" +
                "+====================================================================================================================+\n" +
                "| Início > Excluir Produto                                                                                 " + data + "|\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| AVISO: A exclusão é definitiva e só deve ser efetuada para produtos sem estoque físico ativo!                      |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| SELEÇÃO DO PRODUTO                                                                                                 |\n" +
                "|                                                                                                                    |\n" +
                "| Digite o ID do produto para exclusão: [ 005 ]                                                                      |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| DADOS DO PRODUTO SELECIONADO                                                                                       |\n" +
                "|                                                                                                                    |\n" +
                "| ID: 005                           Nome: HD Seagate Barracuda 2TB SATA                                              |\n" +
                "| Categoria: HD (NCM: 8471.70.10)   Preço de Venda: R$ 596,40                                                        |\n" +
                "| Quantidade em Estoque: 0 unidades Situação: ESTOQUE ZERADO                                                         |\n" +
                "|                                                                                                                    |\n" +
                "| Checagem de Segurança: [ AUTORIZADO ] Não há unidades em estoque físico para este item.                            |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| CONFIRMAÇÃO DA OPERAÇÃO                                                                                            |\n" +
                "|                                                                                                                    |\n" +
                "| Deseja realmente excluir este produto permanentemente do cadastro?                                                 |\n" +
                "|                                                                                                                    |\n" +
                "| [1] Confirmar Exclusão       [2] Cancelar       [0] Voltar ao menu principal                                       |\n" +
                "|                                                                                                                    |\n" +
                "+====================================================================================================================+");
        // entrada scanner compartilhado
        int voltar = entrada.nextInt();
        switch (voltar){
            case 0: telaInicio(); break;
            default: System.out.println("PERMANECENDO");
        }
    }


    static void telaMovimentar() {
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(
                "+====================================================================================================================+\n" +
                "|                                        MOVIMENTAR ESTOQUE (ENTRADA / SAÍDA)                                        |\n" +
                "+====================================================================================================================+\n" +
                "| Início > Movimentar Estoque                                                                              " + data + "|\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| PRODUTO SELECIONADO                                                                                                |\n" +
                "|                                                                                                                    |\n" +
                "| ID: 001 - AMD Ryzen 5 5600 3.5GHz 6-Core                                                                           |\n" +
                "| Saldo Físico Atual: 12 unidades                          Estoque Mínimo: 5 unidades                                |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| OPERAÇÃO E DADOS DA MOVIMENTAÇÃO                                                                                   |\n" +
                "|                                                                                                                    |\n" +
                "| Tipo de Operação:                                                                                                  |\n" +
                "|  [1] ENTRADA (+) -> Compra de Lote, Devolução ou Reposição                                                         |\n" +
                "|  [2] SAÍDA   (-) -> Venda no Balcão, Saída para Montagem ou Baixa por Avaria                                       |\n" +
                "|                                                                                                                    |\n" +
                "| Quantidade a Movimentar:          [ 10   ] unidades                                                                |\n" +
                "| Documento / Nota Fiscal (NF):     [ NF-e 2026/89412                      ]                                         |\n" +
                "| Motivo / Justificativa:           [ Aquisição de lote reposição fornecedor oficial ]                               |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| SIMULAÇÃO DE SALDO RESULTANTE                                                                                      |\n" +
                "|                                                                                                                    |\n" +
                "| Saldo Anterior: 12 un   --->   Movimento: +10 un (Entrada)   --->   Novo Saldo: 22 un                              |\n" +
                "| Novo Status: REGULAR [OK] (17 unidades acima do estoque mínimo)                                                    |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| [1] Confirmar Movimentação       [2] Histórico de Movimentos       [0] Voltar ao menu principal                    |\n" +
                "|                                                                                                                    |\n" +
                "+====================================================================================================================+");
        // entrada scanner compartilhado
        int voltar = entrada.nextInt();
        switch (voltar){
            case 0: telaInicio(); break;
            default: System.out.println("PERMANECENDO");
        }
    }


    static void telaAlerta() {
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(
                "+====================================================================================================================+\n" +
                "|                                                 ALERTAS DE ESTOQUE                                                 |\n" +
                "+====================================================================================================================+\n" +
                "| Início > Alertas e Reposição                                                                             " + data + "|\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| STATUS GERAL DE MONITORAMENTO                                                                                      |\n" +
                "|                                                                                                                    |\n" +
                "| [!] ATENÇÃO: Foram encontrados 2 produtos com estoque crítico que requerem reposição imediata!                     |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| RELAÇÃO DE PRODUTOS ABAIXO DO MÍNIMO                                                                               |\n" +
                "|                                                                                                                    |\n" +
                "| ID   | PRODUTO                        | QTD ATUAL | QTD MÍNIMA | DÉFICIT | STATUS   | SUGESTÃO COMPRA | PRIORIDADE |\n" +
                "+------+--------------------------------+-----------+------------+---------+----------+-----------------+------------+\n" +
                "| 005  | HD Seagate Barracuda 2TB SATA  |      0 un |       3 un |   -3 un | [ZERADO] | Comprar 6 un    | CRÍTICA    |\n" +
                "| 002  | Placa-Mãe B550M Aorus Elite    |      4 un |       5 un |   -1 un | [BAIXO]  | Comprar 10 un   | ALTA       |\n" +
                "+------+--------------------------------+-----------+------------+---------+----------+-----------------+------------+\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| DIRETRIZES DE COMPRA E REPOSIÇÃO                                                                                   |\n" +
                "|                                                                                                                    |\n" +
                "| 1. Produtos [ZERADOS]: Gerar pedido com prioridade máxima junto ao distribuidor para evitar perda de vendas.       |\n" +
                "| 2. Produtos [BAIXOS]: Solicitar cotação de reposição para restabelecer a margem de segurança operacional.          |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| [1] Emitir Ordem de Compra Sugerida       [2] Ir para Movimentar Estoque       [0] Voltar ao menu principal        |\n" +
                "|                                                                                                                    |\n" +
                "+====================================================================================================================+");
        // entrada scanner compartilhado
        int voltar = entrada.nextInt();
        switch (voltar){
            case 0: telaInicio(); break;
            default: System.out.println("PERMANECENDO");
        }
    }


    static void telaCSV() {
        String data = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(
                "+====================================================================================================================+\n" +
                "|                                                    EXPORTAR CSV                                                    |\n" +
                "+====================================================================================================================+\n" +
                "| Início > Exportar CSV                                                                                    " + data + "|\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| OPÇÕES DE RELATÓRIO PARA EXPORTAÇÃO                                                                                |\n" +
                "|                                                                                                                    |\n" +
                "| O arquivo CSV gerado pode ser aberto diretamente no Microsoft Excel, Google Planilhas e LibreOffice Calc.          |\n" +
                "|                                                                                                                    |\n" +
                "|  [1] Catálogo Completo com Tributos Detalhados (NCM, Custo, II, IPI, PIS/COFINS, ICMS, Preço Final)                |\n" +
                "|  [2] Relatório de Reposição de Estoque (Itens com Estoque Baixo ou Zerado para Compras)                            |\n" +
                "|  [3] Extrato Fiscal de Movimentações (Histórico de Entradas, Saídas e Balanços de Notas Fiscais)                   |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| CONFIGURAÇÕES DO ARQUIVO DE EXPORTAÇÃO                                                                             |\n" +
                "|                                                                                                                    |\n" +
                "| Nome do Arquivo:        relatorio_estoque_hardware_2026.csv                                                        |\n" +
                "| Destino padrão:         ./exportacoes/                                                                             |\n" +
                "| Separador de Campos:    Ponto e Vírgula (;)                                                                        |\n" +
                "| Codificação:            UTF-8 (suporte total a caracteres em português)                                            |\n" +
                "| Total de Registros:     32 produtos selecionados para gravação                                                     |\n" +
                "|                                                                                                                    |\n" +
                "+--------------------------------------------------------------------------------------------------------------------+\n" +
                "|                                                                                                                    |\n" +
                "| [1] Gerar e Exportar Arquivo CSV       [2] Alterar Destino       [0] Voltar ao menu principal                      |\n" +
                "|                                                                                                                    |\n" +
                "+====================================================================================================================+");
        // entrada scanner compartilhado
        int voltar = entrada.nextInt();
        switch (voltar){
            case 0: telaInicio(); break;
            default: System.out.println("PERMANECENDO");
        }
    }


    static void telaSair() {
        System.out.println(
                "+====================================================================================================================+\n" +
                "|                                                 SISTEMA ENCERRADO                                                  |\n" +
                "+====================================================================================================================+\n" +
                "|                                                                                                                    |\n" +
                "|                            Obrigado por utilizar o Sistema de Gerenciamento de Estoque!                            |\n" +
                "|                                                                                                                    |\n" +
                "|                                    Sessão finalizada com sucesso em 28/10/2026.                                    |\n" +
                "|                                 Todos os registros e parâmetros foram preservados.                                 |\n" +
                "|                                                                                                                    |\n" +
                "|                                                     Até logo!                                                      |\n" +
                "|                                                                                                                    |\n" +
                "+====================================================================================================================+");
        System.exit(0);
    }

}

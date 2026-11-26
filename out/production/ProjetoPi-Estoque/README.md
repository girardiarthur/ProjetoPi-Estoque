#  Sistema de Gerenciamento de Estoque Tributável

Sistema de console desenvolvido em **Java** como **Projeto Integrador**, focado no controle de estoque de uma loja de hardware com cálculo automático de impostos (**II** e **IPI**), custo total de aquisição, precificação com margem de lucro e exportação de relatórios em **CSV**.

---

## Funcionalidades

- **Dashboard Gerencial:** Exibe o total de produtos cadastrados, unidades em estoque, itens disponíveis, alertas de estoque baixo/esgotado, valor total de aquisição e estimativa consolidada de impostos (II e IPI).
- **CRUD Completo de Produtos:** Cadastro, listagem detalhada, busca por nome (case-insensitive), edição de atributos e exclusão com confirmação.
- **Tributação Automática por Categoria:** Atribuição automática de código **NCM** e alíquotas de **II** e **IPI** de acordo com a categoria do componente de hardware.
- **Controle de Movimentações:** Registro de entradas e saídas de estoque com validação de saldo (impedindo estoque negativo) e consulta de histórico.
- **Exportação para CSV:** Geração do arquivo `estoque.csv` formatado com separador `;` e vírgula decimal, pronto para abertura direta no Microsoft Excel.

---

## Regras de Cálculo Tributário e Precificação

Para cada produto cadastrado, o sistema calcula os valores unitários utilizando as seguintes fórmulas:

$$\text{II} = \text{Valor de Aquisição} \times \text{Alíquota II}$$

$$\text{IPI} = (\text{Valor de Aquisição} + \text{II}) \times \text{Alíquota IPI}$$

$$\text{Custo Total} = \text{Valor de Aquisição} + \text{II} + \text{IPI}$$

$$\text{Preço de Venda} = \text{Custo Total} \times \left(1 + \frac{\text{Margem de Lucro}}{100}\right)$$

> **Configurações padrão do sistema:**
> - **Margem de lucro:** `30%`
> - **Limite para alerta de estoque baixo:** `5 unidades`

---

## Categorias e Alíquotas Suportadas

| Categoria | NCM | Alíquota II | Alíquota IPI |
| :--- | :---: | :---: | :---: |
| **Placa mãe** | `8473.30.41` | 10,8% | 15,0% |
| **Memória RAM** | `8473.30.42` | 10,8% | 15,0% |
| **Placa de vídeo** | `8473.30.43` | 10,8% | 15,0% |
| **SSD** | `8471.70.40` | 10,8% | 9,75% |
| **HD** | `8471.70.10` | 7,2% | 9,75% |
| **Gabinete com fonte** | `8473.30.11` | 10,8% | 6,5% |
| **Cooler** | `8414.59.90` | 12,6% | 0,0% |
| **Fonte** | `8504.40.90` | 12,6% | 9,75% |
| **Processador** | `8542.31.10` | 0,0% | 1,3% |

---

##  Estrutura do Projeto

```text
├── ProjetoPi.java       # Classe principal com menus, validações de entrada e exportação CSV
├── Produto.java         # Modelo de dados do produto em estoque
├── Tributacao.java      # Regras fiscais (NCM, II, IPI) e cálculos de custo/venda
└── Movimentacao.java    # Registro histórico de entradas e saídas do estoque



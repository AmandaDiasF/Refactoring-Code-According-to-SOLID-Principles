\# Projeto: Aplicação de Faturas com SRP



\## Sobre o Projeto

Este projeto originalmente violava o \*\*Single Responsibility Principle (SRP)\*\*, pois a classe `Invoice` acumulava múltiplas responsabilidades, como cálculo, formatação e envio de faturas.  



O objetivo do projeto é demonstrar a aplicação do SRP, separando responsabilidades em classes e pacotes distintos.



---



\## Problemas Identificados

A classe `Invoice` era responsável por:



\- Calcular o total da fatura  

\- Formatar a fatura para exibição  

\- Enviar a fatura por e-mail  



Isso vai contra o princípio de que \*\*cada classe deve ter apenas uma razão para mudar\*\*.



---



\## Refatoração Aplicada

O projeto foi reorganizado para seguir o SRP, separando as responsabilidades em diferentes classes e pacotes.



\### Estrutura dos Pacotes

model

&nbsp;  Invoice.java — Gerencia apenas os dados da fatura (cliente, itens, total)

&nbsp;  Item.java — Representa um item da fatura



service

&nbsp;  InvoiceFormatter.java — Responsável por formatar a fatura para texto

&nbsp;  EmailService.java — Responsável por enviar (simular o envio) da fatura por email



view

&nbsp; Main.java — Responsável pelos testes e execução da aplicação







---



\## Classes Refatoradas



\### `model/Invoice.java`

\*\*Responsabilidade única:\*\* Gerenciar os dados da fatura.  



\- Armazena informações do cliente e lista de itens  

\- Permite adicionar itens  

\- Calcula o total da fatura  

\- Exposição de dados via métodos `get`



\### `model/Item.java`

\*\*Responsabilidade única:\*\* Representar um item da fatura  



\- Campos: nome, quantidade e valor unitário  



\### `service/InvoiceFormatter.java`

\*\*Responsabilidade única:\*\* Gerar uma representação textual da fatura  



\- Recebe um objeto `Invoice`  

\- Formata itens, quantidades e valores para exibição  



\### `service/EmailService.java`

\*\*Responsabilidade única:\*\* Enviar a fatura  



\- Utiliza `InvoiceFormatter` para obter o texto da fatura  

\- Simula o envio da fatura por e-mail  



\### `view/Main.java`

\*\*Responsabilidade única:\*\* Testes e execução da aplicação  



\- Demonstra como utilizar as classes do projeto  



---



\## Benefícios da Refatoração

\- Cada classe agora possui \*\*uma única função principal\*\*  

\- Código mais \*\*limpo, modular e fácil de manter\*\*  

\- Facilita \*\*extensão, testes e compreensão\*\* do sistema




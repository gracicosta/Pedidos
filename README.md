# Sistema de Pedidos em Java

## Descrição

Este projeto é um sistema simples de gerenciamento de pedidos
desenvolvido em Java e executado no terminal. Ele permite cadastrar um
cliente, adicionar produtos a um pedido e exibir um resumo completo da
compra.

O objetivo do projeto é praticar conceitos de Programação Orientada a
Objetos (POO), como:

-   Classes e objetos
-   Enum
-   Listas (ArrayList)
-   Encapsulamento
-   Métodos
-   Relacionamento entre classes

------------------------------------------------------------------------

## Estrutura do Projeto

O projeto possui as seguintes classes:

### Main

Classe principal responsável por executar o programa, ler os dados do
usuário e criar os objetos do sistema.

### Cliente

Representa o cliente que realizou o pedido, contendo: - nome - email -
data de aniversário

### Produto

Representa um produto disponível para compra, contendo: - nome - preço

### ItemPedido

Representa um item dentro do pedido, contendo: - produto - quantidade -
preço - cálculo do subtotal

### Pedido

Responsável por gerenciar o pedido do cliente, contendo: - data do
pedido - status do pedido - lista de itens - cálculo do valor total do
pedido

### StatusPedido

Enum que define os possíveis status de um pedido:

-   PAGAMENTO_PENDENTE
-   PROCESSANDO
-   ENVIADO
-   ENTREGUE

------------------------------------------------------------------------

## Funcionamento do Sistema

O programa executa os seguintes passos:

1.  Solicita os dados do cliente.
2.  Pergunta quantos produtos serão adicionados ao pedido.
3.  Para cada produto são informados:
    -   Nome do produto
    -   Preço
    -   Quantidade
4.  O sistema cria o pedido e adiciona os itens.
5.  Ao final é exibido um resumo completo do pedido.

------------------------------------------------------------------------

## Tecnologias Utilizadas

-   Java
-   Programação Orientada a Objetos
-   Collections (ArrayList)
-   Enum

------------------------------------------------------------------------

## Exemplo de Execução

![img.png](img.png)
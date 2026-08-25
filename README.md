# Desafio Java – Sistema de Pedidos (Cliente, Produto e Pedido)

Desafio final de fixação sobre **Encapsulamento** em Java, reunindo em um único sistema tudo que foi praticado nos exercícios anteriores: atributos privados, construtores, getters, setters, métodos próprios e regras de validação, usando três classes que se relacionam entre si.

## 🎯 Objetivo

Simular um pequeno sistema de pedidos onde:

- Um `Cliente` faz um `Pedido`;
- O `Pedido` é composto por `Produto`s e suas respectivas quantidades;
- Cada `Produto` controla seu próprio estoque, sem permitir que ele seja alterado livremente por fora.

## 🗂️ Estrutura do projeto

```
Desafio-Java/
├── src/
│   ├── module-info.java
│   └── desafio/
│       ├── Cliente.java     # Dados do cliente (nome, cpf, email)
│       ├── Produto.java     # Dados do produto (nome, estoque, preço)
│       ├── Pedido.java      # Junta cliente + itens, calcula o valor total
│       └── Principal.java   # Classe de teste (main)
└── bin/                     # Arquivos .class compilados
```

## 🧩 Classe `Cliente`

Atributos privados:

| Atributo | Tipo     | Regra de validação                |
|----------|----------|-------------------------------------|
| `nome`   | `String` | Não pode ser nulo ou vazio          |
| `cpf`    | `String` | Deve ter exatamente 11 dígitos      |
| `email`  | `String` | Deve conter `@`                     |

O construtor recebe os três dados e os repassa para os próprios setters (`setNome`, `setCpf`, `setEmail`), garantindo que a validação valha também na criação do objeto — não é possível criar um `Cliente` com dados inválidos.

## 📦 Classe `Produto`

Atributos privados:

| Atributo  | Tipo     | Regra de validação                          |
|-----------|----------|------------------------------------------------|
| `nome`    | `String` | Não pode ser nulo ou vazio                      |
| `estoque` | `int`    | Não pode ser negativo                           |
| `preco`   | `double` | Deve ser maior que zero                         |

Além dos getters/setters, o `Produto` tem dois métodos próprios que protegem o estoque de ser manipulado de forma inconsistente:

```java
public boolean baixarEstoque(int qntd) {
    if (qntd <= 0) {
        System.out.println("Quantidade para baixa invalida!");
        return false;
    }
    if (qntd > estoque) {
        System.out.println("Estoque insuficiente de \"" + nome + "\"! Disponível: " + estoque);
        return false;
    }
    estoque -= qntd;
    return true;
}

public void reporEstoque(int qntd) {
    if (qntd > 0) {
        estoque += qntd;
    } else {
        System.out.println("Quantidade de reposição invalida!");
    }
}
```

- `baixarEstoque()` retorna `boolean` para avisar quem chamou se a operação deu certo — é assim que o `Pedido` sabe se pode ou não adicionar o item.
- Não existe um `setEstoque()` de uso livre para subtrair quantidade: toda saída de estoque passa obrigatoriamente por `baixarEstoque()`.

## 🧾 Classe `Pedido`

Reúne um `Cliente` e uma lista de itens (produto + quantidade + subtotal), calculando o valor total automaticamente conforme itens são adicionados.

```java
public void adicionarItem(Produto produto, int quantidade) {
    if (produto == null) {
        System.out.println("Produto inválido!");
        return;
    }
    if (quantidade <= 0) {
        System.out.println("Quantidade inválida! Deve ser maior que zero.");
        return;
    }

    boolean baixaRealizada = produto.baixarEstoque(quantidade);

    if (baixaRealizada) {
        double subtotal = produto.getPreco() * quantidade;
        itens.add(new ItemPedido(produto, quantidade, subtotal));
        valorTotal += subtotal;
        System.out.println(quantidade + "x \"" + produto.getNome()
                + "\" adicionado(s) ao pedido. Subtotal: R$ " + subtotal);
    }
}
```

Repare que o `Pedido` **nunca mexe diretamente** no atributo `estoque` do `Produto` — ele apenas chama `baixarEstoque()` e reage ao resultado (`true`/`false`). Cada classe continua responsável por proteger seus próprios dados.

A classe `ItemPedido` (classe auxiliar privada, aninhada dentro de `Pedido`) guarda o produto, a quantidade e o subtotal de cada item, também com atributos privados e apenas getters.

## ▶️ Classe `Principal`

Classe de teste que cria um cliente, dois produtos, monta um pedido e testa tanto os casos válidos quanto os inválidos (estoque insuficiente, quantidade negativa).

```java
Cliente cliente = new Cliente("Maria Joana", "12345678901", "mariaj_gatinha@email.com");

Produto notebook = new Produto("Notebook", 5, 3500.00);
Produto mouse = new Produto("Mouse sem fio", 20, 80.00);

Pedido pedido = new Pedido(cliente);

pedido.adicionarItem(notebook, 2);
pedido.adicionarItem(mouse, 3);

pedido.adicionarItem(notebook, 10); // estoque insuficiente
pedido.adicionarItem(mouse, -1);    // quantidade inválida

pedido.exibirResumo();
```

### Saída esperada

```
2x "Notebook" adicionado(s) ao pedido. Subtotal: R$ 7000.0
3x "Mouse sem fio" adicionado(s) ao pedido. Subtotal: R$ 240.0
-----------------------------------------------------------------------
Estoque insuficiente de "Notebook"! Disponível: 3
Quantidade inválida! Deve ser maior que zero.
-----------------------------------------------------------------------
===== Resumo do Pedido =====
Cliente: Maria Joana
Itens:
- 2x Notebook (R$ 3500.0 cada) = R$ 7000.0
- 3x Mouse sem fio (R$ 80.0 cada) = R$ 240.0
Valor total: R$ 7240.0
=============================
-----
Estoque restante de notebooks: 3
Estoque restante de mouses: 17
```

## 💡 Onde o encapsulamento foi aplicado

- **Atributos privados em todas as classes** (`Cliente`, `Produto`, `Pedido`, `ItemPedido`) — nenhum dado é acessado ou alterado diretamente de fora.
- **Validações nos setters** — CPF com 11 dígitos, e-mail com `@`, preço maior que zero, estoque nunca negativo.
- **Construtores reaproveitando os setters** — os dados já nascem validados, não só quando alterados depois.
- **Estoque protegido dentro do próprio `Produto`** — só é alterado através de `baixarEstoque()` e `reporEstoque()`, nunca por atribuição direta.
- **Nenhuma classe invade os dados internos da outra** — o `Pedido` pede permissão ao `Produto` (`baixarEstoque()`) em vez de manipular o estoque diretamente.

Em resumo: o encapsulamento garante que os dados nunca fiquem em um estado inválido, e que cada classe seja a única responsável por proteger e controlar suas próprias informações.

## ▶️ Como executar

Pré-requisito: **JDK 9+** instalado (o projeto usa `module-info.java`).

```bash
cd Desafio-Java/src
javac desafio/*.java module-info.java -d ../bin
java --module-path ../bin --module EncapsulamentoFinal/desafio.Principal
```

Ou, de forma mais simples, ignorando o sistema de módulos:

```bash
cd Desafio-Java/src/desafio
javac *.java
java Principal
```

## 📚 Tecnologias

- Java (projeto criado no Eclipse, com estrutura `src`/`bin` e `module-info.java`)

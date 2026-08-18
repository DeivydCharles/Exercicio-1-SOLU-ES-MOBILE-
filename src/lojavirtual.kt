class Produto(
    val id: Int,
    val nome: String,
    val preco: Double,
    var estoque: Int
) {
    fun exibirDetalhes() {
        println(
            "ID: $id | Produto: $nome | " +
                    "Preço: R$ %.2f | Estoque: $estoque".format(preco)
        )
    }
}


class Cliente(
    val id: Int,
    val nome: String,
    var saldo: Double
) {
    fun adicionarSaldo(valor: Double) {
        saldo += valor
    }
}


class CarrinhoDeCompras {

    private val produtos = mutableListOf<Pair<Produto, Int>>()

    fun adicionarProduto(produto: Produto, quantidade: Int) {

        if (quantidade <= 0) {
            println("Quantidade inválida!")
            return
        }

        if (produto.estoque < quantidade) {
            println("Estoque insuficiente!")
            return
        }

        produtos.add(Pair(produto, quantidade))

        println("$quantidade unidade(s) de ${produto.nome} adicionada(s) ao carrinho!")
    }

    fun removerProduto(produto: Produto) {

        val item = produtos.find { it.first == produto }

        if (item != null) {
            produtos.remove(item)
            println("${produto.nome} removido do carrinho!")
        }
    }

    fun exibirCarrinho() {

        if (produtos.isEmpty()) {
            println("Carrinho vazio!")
            return
        }

        println("\n--- CARRINHO ---")

        for (item in produtos) {

            val produto = item.first
            val quantidade = item.second

            val subtotal = produto.preco * quantidade

            println(
                "${produto.nome} | " +
                        "Quantidade: $quantidade | " +
                        "Subtotal: R$ %.2f".format(subtotal)
            )
        }

        println("Total: R$ %.2f".format(calcularTotal()))
    }

    fun calcularTotal(): Double {

        var total = 0.0

        for (item in produtos) {

            val produto = item.first
            val quantidade = item.second

            total += produto.preco * quantidade
        }

        return total
    }

    fun getProdutos(): List<Pair<Produto, Int>> {
        return produtos
    }
}


class Loja(
    private val produtos: MutableList<Produto>
) {

    fun listarProdutos() {

        println("\n--- PRODUTOS DA LOJA ---")

        for (produto in produtos) {
            produto.exibirDetalhes()
        }
    }

    fun buscarProduto(id: Int): Produto? {
        return produtos.find { it.id == id }
    }

    fun finalizarCompra(
        cliente: Cliente,
        carrinho: CarrinhoDeCompras
    ) {

        val total = carrinho.calcularTotal()

        if (total == 0.0) {
            println("Carrinho vazio!")
            return
        }

        if (cliente.saldo < total) {

            println("\nSaldo insuficiente!")
            println("Seu saldo: R$ %.2f".format(cliente.saldo))
            println("Valor da compra: R$ %.2f".format(total))
            println("Compra cancelada!")

            return
        }

        for (item in carrinho.getProdutos()) {

            val produto = item.first
            val quantidade = item.second

            produto.estoque -= quantidade
        }

        cliente.saldo -= total

        println("\nCompra realizada com sucesso!")
        println("Valor da compra: R$ %.2f".format(total))
        println("Saldo restante: R$ %.2f".format(cliente.saldo))
    }
}


fun main() {

    val produto1 = Produto(
        1,
        "Notebook",
        3000.00,
        5
    )

    val produto2 = Produto(
        2,
        "Mouse",
        80.00,
        10
    )

    val produto3 = Produto(
        3,
        "Teclado",
        150.00,
        8
    )

    val produtos = mutableListOf(
        produto1,
        produto2,
        produto3
    )

    val loja = Loja(produtos)

    print("Digite seu nome: ")
    val nome = readLine() ?: "Cliente"

    print("Digite o saldo disponível: R$ ")
    val saldo = readLine()?.toDoubleOrNull() ?: 0.0

    val cliente = Cliente(
        1,
        nome,
        saldo
    )

    println("\nOlá, ${cliente.nome}!")

    println(
        "Seu saldo é: R$ %.2f".format(cliente.saldo)
    )

    loja.listarProdutos()

    print("\nDigite o ID do produto que deseja comprar: ")

    val idProduto = readLine()?.toIntOrNull()

    if (idProduto == null) {
        println("ID inválido!")
        return
    }

    val produtoEscolhido = loja.buscarProduto(idProduto)

    if (produtoEscolhido == null) {
        println("Produto não encontrado!")
        return
    }

    print("Digite a quantidade: ")

    val quantidade = readLine()?.toIntOrNull()

    if (quantidade == null) {
        println("Quantidade inválida!")
        return
    }

    val carrinho = CarrinhoDeCompras()

    carrinho.adicionarProduto(
        produtoEscolhido,
        quantidade
    )

    carrinho.exibirCarrinho()

    print("\nDeseja finalizar a compra? (s/n): ")

    val resposta = readLine()

    if (resposta?.lowercase() == "s") {

        loja.finalizarCompra(
            cliente,
            carrinho
        )

    } else {

        println("Compra cancelada.")
    }
}
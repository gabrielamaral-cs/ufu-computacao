package POO.prova1;

public class Loja {
    private Produto[] osProdutos = new Produto[2];

    public Loja() {
        osProdutos[0] = new Produto("bola", 20, 25.0);
        osProdutos[1] = new Produto("tenis", 10, 100.0);
    }

    public Double vendaloja(String nome, int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida");
            return 0.0;
        }
        int i = 0;
        while (i < osProdutos.length && !osProdutos[i].getDescricao().equalsIgnoreCase(nome)) {
            i++;
        }
        return osProdutos[i].venda(quantidade);

    }

    public int reposicaoLoja(String nome, int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida");
            return 0;
        }
        int i = 0;
        while (i < osProdutos.length && !osProdutos[i].getDescricao().equalsIgnoreCase(nome)) {
            i++;
        }
        return osProdutos[i].reposicao(quantidade);
    }

    public int consultarEstoque(String nome) {
        int i = 0;
        while (i < osProdutos.length && !osProdutos[i].getDescricao().equalsIgnoreCase(nome)) {
            i++;
        }
        return osProdutos[i].getQuantidade();
    }

    public void imprimirTabelaPrecos() {
        for (int i = 0; i < osProdutos.length; i++) {
            System.out.println(osProdutos[i].getDescricao() + " | " + osProdutos[i].getPreco());
        }
    }

    public void imprimirTabelaEstoque() {
        for (int i = 0; i < osProdutos.length; i++) {
            System.out.println(osProdutos[i].getDescricao() + " | " + osProdutos[i].getQuantidade());
        }
    }

    public static void main(String[] args) {
        Loja minhaLoja = new Loja();

        // Faz as vendas (10 bolas e 3 tenis)
        double valorVenda1 = minhaLoja.vendaloja("bola", 10);
        System.out.println("Valor total da venda de bolas: R$ " + valorVenda1);

        double valorVenda2 = minhaLoja.vendaloja("tenis", 3);
        System.out.println("Valor total da venda de tênis: R$ " + valorVenda2);

        // Faz a reposição de 5 bolas
        minhaLoja.reposicaoLoja("bola", 5);

        System.out.println("\n--- Estoque Atualizado ---");
        minhaLoja.imprimirTabelaEstoque();
    }
}

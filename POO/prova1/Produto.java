package POO.prova1;

public class Produto {

    private String descricao;
    private int quantidade;
    private Double preco;

    public Produto(String descricao, int quantidade, Double preco){
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public Double venda(int v){
        if(quantidade < v){
            System.out.println("Quantidade invalida");
            return 0.0;
        }
        this.quantidade = quantidade - v;
        return this.preco * v;
    }
    
    public int reposicao(int r){
        if(r<=0){
            System.out.println("Reposicao inválida");
            return 0;
        }
        this.quantidade = quantidade + r;
        System.out.println("Reposicao bem sucedida");
        return r;
    }

    public String getDescricao(){
        return this.descricao;
    }

    public int getQuantidade(){
        return this.quantidade;
    }

    public Double getPreco(){
        return this.preco;
    }

}

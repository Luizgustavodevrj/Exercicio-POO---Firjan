package avpoo.ex1;



public class Produto {
    private String nomeProduto;
    private Double valorProduto;
    private int anoProduto;

    public Produto() {
    }

    public Produto(String nomeProduto, Double valorProduto, int anoProduto) {
        this.nomeProduto = nomeProduto;
        this.valorProduto = valorProduto;
        this.anoProduto = anoProduto;
    }

    public void exibeProduto(){
        System.out.println("Nome do Produto: " + nomeProduto);
        System.out.println("Valor do Produto: R$ " + valorProduto);
        System.out.println("Ano do Produto: " + anoProduto);
    }
}

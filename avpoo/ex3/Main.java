package avpoo.ex3;

public class Main {
    public static void main(String[] args) {

        Produto produto = new Produto(25, 10, "Cimento", 45.90);

        System.out.println("Id: " + produto.getId());
        System.out.println("Nome: " + produto.getNome());
        System.out.println("Quantidade: " + produto.getQuantidade());
        System.out.println("Preço:  " + produto.getPreco());
    }
}

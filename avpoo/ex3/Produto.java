package avpoo.ex3;

public class Produto {

    private int id;
    private int quantidade;
    private String nome;
    private double preco;

    public Produto(int id, int quantidade, String nome, double preco) {
        this.id = 1;
        this.quantidade = 0;
        this.nome = "";
        this.preco = 0.0;

        setId(id);
        setQuantidade(quantidade);
        setNome(nome);
        setPreco(preco);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id >= 1 && id <= 9999) {
            this.id = id;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null) {
            this.nome = nome;
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        }
    }
}

package avpoo.ex4;

public class Funcionario {
    private String nome;
    private double salario;
    private String cpf;

    public Funcionario(String nome, double salario, String cpf) {
        setNome(nome);
        setSalario(salario);
        setCpf(cpf);
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        }
    }

    public double getSalario() {
        return salario;
    }

    public void setCpf(String cpf) {
        if (cpf != null && cpf.length() <= 11) {
            this.cpf = cpf;
        }
    }

    public String getCpf() {
        return cpf;
    }
}

package avpoo.ex4;

public class Main {
    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario(
                "Luiz Gustavo",
                3200.00,
                "12345678901"
        );

        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("Salario:  " + funcionario.getSalario());
        System.out.println("Cpf: " + funcionario.getCpf());
    }
}

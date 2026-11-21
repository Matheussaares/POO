package lista3;

public class Main {
    public static void main(String[] args) {
        Funcionario clt = new FuncionarioCLT("Ana", 3000.0);
        Funcionario pj = new FuncionarioPJ("Carlos", 5000.0);

        System.out.printf("Funcionário CLT: %s | Salário final: R$ %.2f%n", clt.getNome(), clt.calcularSalario());
        System.out.printf("Funcionário PJ: %s | Salário final: R$ %.2f%n", pj.getNome(), pj.calcularSalario());
    }
}
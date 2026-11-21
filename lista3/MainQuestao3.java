package lista3;

public class MainQuestao3 {
    public static void main(String[] args) {
        ContaBancaria cc = new ContaCorrente("Mariana", 1000.0);
        ContaBancaria cp = new ContaPoupanca("Rafael", 1000.0);

        cc.depositar(200.0);
        cc.sacar(150.0);

        cp.depositar(300.0);
        cp.sacar(150.0);

        System.out.printf("Conta Corrente (%s) | Saldo final: R$ %.2f%n", cc.getTitular(), cc.getSaldo());
        System.out.printf("Conta Poupança (%s) | Saldo final: R$ %.2f%n", cp.getTitular(), cp.getSaldo());
    }
}
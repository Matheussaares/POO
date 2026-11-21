package lista3;

public class ContaCorrente extends ContaBancaria {
    private static final double TAXA_SAQUE = 2.00;

    public ContaCorrente(String titular, double saldoInicial) {
        super(titular, saldoInicial);
    }

    @Override
    public void sacar(double valor) {
        double totalDebito = valor + TAXA_SAQUE;
        if (valor > 0 && saldo >= totalDebito) {
            saldo -= totalDebito;
        }
    }
}
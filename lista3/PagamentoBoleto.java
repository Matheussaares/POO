package lista3;

public class PagamentoBoleto implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("Modalidade: Boleto | Boleto gerado com vencimento para o valor de R$ %.2f.%n", valor);
    }
}
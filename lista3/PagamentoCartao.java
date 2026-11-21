package lista3;

public class PagamentoCartao implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("Modalidade: Cartão | Transação autorizada no valor de R$ %.2f.%n", valor);
    }
}
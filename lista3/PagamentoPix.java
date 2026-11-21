package lista3;

public class PagamentoPix implements Pagamento {
    @Override
    public void processarPagamento(double valor) {
        System.out.printf("Modalidade: PIX | Pagamento instantâneo processado no valor de R$ %.2f.%n", valor);
    }
}
package lista3;

public class MainQuestao4 {
    public static void main(String[] args) {
        Pagamento[] pagamentos = {
            new PagamentoPix(),
            new PagamentoCartao(),
            new PagamentoBoleto()
        };

        double[] valores = {120.50, 350.00, 89.90};

        for (int i = 0; i < pagamentos.length; i++) {
            pagamentos[i].processarPagamento(valores[i]);
        }
    }
}
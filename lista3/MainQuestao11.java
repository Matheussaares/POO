package lista3;

public class MainQuestao11 {
    public static void main(String[] args) {
        try {
            ItemPedido fisico1 = new ProdutoFisico("Teclado Mecânico", 220.00);
            ItemPedido digital1 = new ProdutoDigital("Curso de Java POO", 120.00);
            ItemPedido fisico2 = new ProdutoFisico("Mouse sem Fio", 85.00);
            ProdutoDigital digital2 = new ProdutoDigital("E-book de Arquitetura", 60.00);

            ItemPedido[] itens = { fisico1, digital1, fisico2, digital2 };

            System.out.println("--- Preços finais dos itens ---");
            for (ItemPedido item : itens) {
                System.out.printf("%s | Preço final: R$ %.2f%n", item.getNome(), item.calcularPrecoFinal());
            }

            double precoComDesconto = digital2.aplicarDesconto(20.0);
            System.out.printf(
                "%nProduto digital \"%s\" com 20%% de desconto: R$ %.2f%n",
                digital2.getNome(), precoComDesconto
            );
        } catch (PrecoInvalidoException e) {
            System.out.println("Erro ao criar item válido: " + e.getMessage());
        }

        System.out.println("\n--- Teste de cadastro com preço inválido ---");
        try {
            ItemPedido invalido = new ProdutoFisico("Fone USB", 0.0);
            System.out.println("Cadastrado: " + invalido.getNome());
        } catch (PrecoInvalidoException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }
    }
}
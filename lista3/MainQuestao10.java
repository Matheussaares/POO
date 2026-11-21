package lista3;

public class MainQuestao10 {
    public static void main(String[] args) {
        Conta contaOrigem = new Conta("001-A", 500.00);
        Conta contaDestino = new Conta("002-B", 200.00);

        // Transferência válida
        try {
            contaOrigem.transferir(contaDestino, 150.00);
        } catch (SaldoInsuficienteException | IllegalArgumentException e) {
            System.out.println("Erro na transferência: " + e.getMessage());
        }

        // Transferência inválida: saldo insuficiente
        try {
            contaOrigem.transferir(contaDestino, 1000.00);
        } catch (SaldoInsuficienteException | IllegalArgumentException e) {
            System.out.println("Erro na transferência: " + e.getMessage());
        }

        // Transferência inválida: valor menor ou igual a zero
        try {
            contaOrigem.transferir(contaDestino, 0.0);
        } catch (SaldoInsuficienteException | IllegalArgumentException e) {
            System.out.println("Erro na transferência: " + e.getMessage());
        }

        // Transferência inválida: conta de destino nula
        try {
            contaOrigem.transferir(null, 50.00);
        } catch (SaldoInsuficienteException | IllegalArgumentException e) {
            System.out.println("Erro na transferência: " + e.getMessage());
        }

        System.out.printf("Saldo final conta %s: R$ %.2f%n", contaOrigem.getNumero(), contaOrigem.getSaldo());
        System.out.printf("Saldo final conta %s: R$ %.2f%n", contaDestino.getNumero(), contaDestino.getSaldo());
    }
}
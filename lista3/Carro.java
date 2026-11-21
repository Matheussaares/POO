package lista3;

public class Carro extends Veiculo {
    public Carro(String modelo, int velocidadeInicial) {
        super(modelo, velocidadeInicial);
    }

    @Override
    public void acelerar() {
        velocidadeAtual += 10;
        System.out.printf("Carro %s acelerou (+10 km/h) | Velocidade atual: %d km/h%n", modelo, velocidadeAtual);
    }
}
package lista3;

public class CarroEletrico extends Veiculo implements Eletrico {
    public CarroEletrico(String modelo, int velocidadeInicial) {
        super(modelo, velocidadeInicial);
    }

    @Override
    public void acelerar() {
        velocidadeAtual += 15;
        System.out.printf("Carro elétrico %s acelerou (+15 km/h) | Velocidade atual: %d km/h%n", modelo, velocidadeAtual);
    }

    @Override
    public void carregarBateria() {
        System.out.printf("Carro elétrico %s carregando a bateria...%n", modelo);
    }
}
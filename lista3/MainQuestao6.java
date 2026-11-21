package lista3;

public class MainQuestao6 {
    public static void main(String[] args) {
        Carro carro = new Carro("HB20", 0);
        CarroEletrico eletrico = new CarroEletrico("BYD Dolphin", 0);

        carro.acelerar();
        carro.acelerar();

        eletrico.acelerar();
        eletrico.acelerar();
        eletrico.carregarBateria();
    }
}
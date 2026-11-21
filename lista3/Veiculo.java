package lista3;

public abstract class Veiculo {
    protected String modelo;
    protected int velocidadeAtual;

    public Veiculo(String modelo, int velocidadeInicial) {
        this.modelo = modelo;
        this.velocidadeAtual = velocidadeInicial;
    }

    public String getModelo() {
        return modelo;
    }

    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    public abstract void acelerar();
}
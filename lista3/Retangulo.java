package lista3;

public class Retangulo extends FormaGeometrica {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    public double getLargura() {
        return largura;
    }

    public double getAltura() {
        return altura;
    }

    @Override
    public String getNomeForma() {
        return "Retângulo";
    }

    @Override
    public double calcularArea() {
        return largura * altura;
    }
}
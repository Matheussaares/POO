package lista3;

public class MainQuestao2 {
    public static void main(String[] args) {
        FormaGeometrica[] formas = {
            new Circulo(3.0),
            new Retangulo(4.0, 5.0),
            new Triangulo(6.0, 4.0)
        };

        for (FormaGeometrica forma : formas) {
            System.out.printf("Forma: %s | Área: %.2f%n", forma.getNomeForma(), forma.calcularArea());
        }
    }
}
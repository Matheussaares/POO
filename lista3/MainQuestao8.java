package lista3;

public class MainQuestao8 {
    public static void main(String[] args) {
        try {
            Produto p1 = new Produto("Teclado Mecânico", 250.00, 10);
            System.out.println("Cadastrado com sucesso -> " + p1);

            Produto p2 = new Produto("", 120.00, 5);
            System.out.println("Cadastrado com sucesso -> " + p2);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        }

        try {
            Produto p3 = new Produto("Mouse Gamer", 0.0, 4);
            System.out.println("Cadastrado com sucesso -> " + p3);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        }

        try {
            Produto p4 = new Produto("Monitor 24\"", 890.00, -2);
            System.out.println("Cadastrado com sucesso -> " + p4);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        }
    }
}
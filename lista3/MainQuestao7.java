package lista3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainQuestao7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite o primeiro número inteiro: ");
            int dividendo = scanner.nextInt();

            System.out.print("Digite o segundo número inteiro: ");
            int divisor = scanner.nextInt();

            int resultado = dividendo / divisor;
            System.out.println("Resultado da divisão: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Erro: não é possível dividir por zero.");
        } catch (InputMismatchException e) {
            System.out.println("Erro: digite apenas números inteiros válidos.");
        } finally {
            System.out.println("Operação encerrada.");
            scanner.close();
        }
    }
}
package lista2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Zoologico zoologico = new Zoologico();
        int opcao = 0;

        do {
            System.out.println("\n--- MENU ZOOLÓGICO ---");
            System.out.println("1. Adicionar animal");
            System.out.println("2. Listar todos os animais");
            System.out.println("3. Remover animal");
            System.out.println("4. Emitir som de um animal");
            System.out.println("5. Testar habilidade de um animal");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                scanner.next();
                System.out.println("Opção inválida! Tente novamente.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("\nEscolha o tipo de animal:");
                    System.out.println("1. Gato");
                    System.out.println("2. Cachorro");
                    System.out.println("3. Pássaro");
                    System.out.print("Tipo: ");
                    int tipo = scanner.nextInt();

                    System.out.print("ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();

                    System.out.print("Peso: ");
                    double peso = scanner.nextDouble();

                    Animal novoAnimal = null;
                    if (tipo == 1) {
                        novoAnimal = new Gato(id, nome, idade, peso);
                    } else if (tipo == 2) {
                        novoAnimal = new Cachorro(id, nome, idade, peso);
                    } else if (tipo == 3) {
                        novoAnimal = new Passaro(id, nome, idade, peso);
                    } else {
                        System.out.println("Tipo de animal inválido!");
                        break;
                    }

                    boolean adicionado = zoologico.adicionarAnimal(novoAnimal);
                    if (adicionado) {
                        System.out.println("Animal adicionado com sucesso!");
                    } else {
                        System.out.println("Erro: Já existe um animal cadastrado com o ID " + id);
                    }
                    break;

                case 2:
                    System.out.println("\n--- LISTA DE ANIMAIS ---");
                    if (zoologico.listarAnimais().isEmpty()) {
                        System.out.println("Nenhum animal registado no zoológico.");
                    } else {
                        for (Animal animal : zoologico.listarAnimais()) {
                            System.out.println("ID: " + animal.getId() + " | Nome: " + animal.getNome() + 
                                               " | Idade: " + animal.getIdade() + " anos | Peso: " + animal.getPeso() + " kg");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Informe o ID do animal a remover: ");
                    long idRemover = scanner.nextLong();
                    boolean removido = zoologico.removerAnimal(idRemover);
                    System.out.println("Animal removido: " + removido);
                    break;

                case 4:
                    System.out.print("Informe o ID do animal para emitir som: ");
                    long idSom = scanner.nextLong();
                    Animal animalSom = zoologico.buscarAnimal(idSom);
                    if (animalSom != null) {
                        System.out.println(animalSom.getNome() + " diz " + animalSom.emitirSom());
                    } else {
                        System.out.println("Animal não encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("Informe o ID do animal: ");
                    long idHab = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Informe a habilidade a testar: ");
                    String habilidade = scanner.nextLine();

                    Animal animalHab = zoologico.buscarAnimal(idHab);
                    if (animalHab != null) {
                        System.out.println(animalHab.realizarHabilidade(habilidade));
                    } else {
                        System.out.println("Animal não encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("A encerrar o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Escolha entre 1 e 6.");
            }
        } while (opcao != 6);

        scanner.close();
    }
}
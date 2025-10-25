package Menu_de_manipulacao_de_vetores;

import java.util.Arrays;
import java.util.Scanner;
import java.util.InputMismatchException;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcao, p, tamanhoVetor = 0;
        Vetor vetor = new Vetor(new int[0], 0);


        do {
            try {

                System.out.println("\n==== Menu ====\n");
                System.out.println("7 - Ordenar vetor");
                System.out.println("6 - Criar vetor");
                System.out.println("5 - Limpar vetor");
                System.out.println("4 - Visualizar vetor");
                System.out.println("3 - Preencher vetor");
                System.out.println("1 - Dobrar tamanho do vetor e preencher");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");
                opcao = sc.nextInt();
                System.out.println();

                switch (opcao) {
                    case 7:
                        if (vetor.tamanho == 0) {
                            System.out.println("Vetor vazio. Nada a ordenar!");
                        } else {
                            Vetor.bubbleSort(vetor.vetor);
                            System.out.println("Vetor ordenado!");
                        }
                        break;

                    case 6:
                        do {
                            System.out.print("Digite o tamanho do vetor (maior que zero): ");
                            tamanhoVetor = sc.nextInt();
                            if (tamanhoVetor <= 0) {
                                System.out.println("Tamanho inválido! Tente novamente.");
                            }
                        } while (tamanhoVetor <= 0);
                        vetor = new Vetor(new int[tamanhoVetor], 0);
                        System.out.println("Vetor criado com tamanho " + tamanhoVetor);
                        break;

                    case 5:
                        vetor.limpar();
                        System.out.println("Vetor limpo!");
                        break;

                    case 4:
                        if (vetor.tamanho == 0) {
                            System.out.println("Vetor vazio\n");
                        } else {
                            System.out.println("Vetor: " + Arrays.toString(vetor.vetor));
                        }
                        break;

                    case 3:
                        if (vetor.vetor.length == 0) {
                            System.out.println("Crie o vetor primeiro (opção 6)!");
                            break;
                        }
                        System.out.println("1 - Preencher com números aleatórios");
                        System.out.println("2 - Preencher manualmente");
                        int op = sc.nextInt();
                        if (op == 1) {
                            System.out.print("Digite o menor número: ");
                            int menor = sc.nextInt();
                            System.out.print("Digite o maior número: ");
                            int maior = sc.nextInt();
                            if (menor > maior) {
                                System.out.println("Intervalo inválido! O menor não pode ser maior que o maior.");
                                break;
                            }
                            vetor.PreencherNumAleatorios(menor, maior);
                            System.out.println("Vetor preenchido com números aleatórios!");
                        } else if (op == 2) {
                            for (int i = vetor.tamanho; i < vetor.vetor.length; i++) {
                                System.out.print("Digite o valor da posição " + (i + 1) + ": ");
                                p = sc.nextInt();
                                vetor.adicionar(p);
                            }
                            System.out.println("Vetor preenchido manualmente!");
                        }else {
                            System.out.println("[Erro]");
                        }
                        break;

                    case 1:
                        if (vetor.vetor.length == 0) {
                            System.out.println("Crie o vetor primeiro (opção 6)!");
                            break;
                        }
                        vetor.aumentaVetor();
                        for (int i = vetor.tamanho; i < vetor.vetor.length; i++) {
                            System.out.print("Digite o valor da posição " + (i + 1) + ": ");
                            p = sc.nextInt();
                            vetor.adicionar(p);
                        }
                        System.out.println("Vetor dobrado e preenchido!");
                        break;

                    case 0:
                        System.out.println("Finalizando...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[Erro]...");
                sc.nextLine();
                opcao = -1;

            }


        } while (opcao != 0);
        sc.close();
    }
}

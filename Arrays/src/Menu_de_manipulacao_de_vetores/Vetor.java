package Menu_de_manipulacao_de_vetores;

import java.util.Random;

public class Vetor {
    private Random random = new Random();

    // Variáveis
    int[] vetor;
    int tamanho;

    // Construtor
    public Vetor(int[] vetor, int tamanho) {
        this.vetor = vetor;
        this.tamanho = tamanho;
    }

    // Adiciona um valor ao vetor (aumenta se necessário)
    public void adicionar(int valor) {
        if (tamanho == vetor.length) {
            aumentaVetor();
        }
        vetor[tamanho] = valor;
        tamanho++;
    }

    // Dobrar a capacidade do vetor
    public void aumentaVetor() {
        int[] novoVetor = new int[vetor.length * 2];
        for (int i = 0; i < vetor.length; i++) {
            novoVetor[i] = vetor[i];
        }
        vetor = novoVetor;
    }

    // Limpar o vetor
    public void limpar() {
        for (int i = 0; i < tamanho; i++) {
            vetor[i] = 0;
        }
        tamanho = 0;
    }

    // Preencher com números aleatórios
    public void PreencherNumAleatorios(int menor, int maior) {
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = random.nextInt(maior - menor + 1) + menor;
        }
        tamanho = vetor.length;
    }

    // Ordenação bubble sort
    public static void bubbleSort(int[] vetor) {
        int tamanho = vetor.length;
        boolean trocou;
        for (int i = 0; i < tamanho - 1; i++) {
            trocou = false;
            for (int j = 0; j < tamanho - 1 - i; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                    trocou = true;
                }
            }
            if (!trocou) break;
        }
    }
}

package org.example.grafo.Aventura_Rapida;
import java.util.Scanner;

public class ExemploGrafo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // mapa do parque
        Grafo<String> hopiHari = new Grafo<>();

        // Adiciona os Vértices (Atrações)
        hopiHari.adicionarVertice("Entrada");
        hopiHari.adicionarVertice("Giranda Mundi");
        hopiHari.adicionarVertice("Katakumb");
        hopiHari.adicionarVertice("Vulaviking");
        hopiHari.adicionarVertice("Speedi '64");
        hopiHari.adicionarVertice("Parangole");
        hopiHari.adicionarVertice("Spleshi");
        hopiHari.adicionarVertice("Rio Bravo");


        // Adiciona as Arestas (Caminhos) com suas distâncias Adicionei nos dois sentidos (mão dupla)

        hopiHari.adicionarAresta(650.0, "Entrada", "Giranda Mundi");
        hopiHari.adicionarAresta(650.0, "Giranda Mundi", "Entrada");

        hopiHari.adicionarAresta(250.0, "Giranda Mundi", "Katakumb");
        hopiHari.adicionarAresta(250.0, "Katakumb", "Giranda Mundi");

        hopiHari.adicionarAresta(26.0, "Katakumb", "Vulaviking");
        hopiHari.adicionarAresta(26.0, "Vulaviking", "Katakumb");

        hopiHari.adicionarAresta(290.0, "Vulaviking", "Speedi '64");
        hopiHari.adicionarAresta(290.0, "Speedi '64", "Vulaviking");

        hopiHari.adicionarAresta(300.0, "Speedi '64", "Parangole");
        hopiHari.adicionarAresta(300.0, "Parangole", "Speedi '64");

        hopiHari.adicionarAresta(86.0, "Spleshi", "Rio Bravo");
        hopiHari.adicionarAresta(86.0, "Rio Bravo", "Spleshi");

        hopiHari.adicionarAresta(150.0, "Parangole", "Spleshi");
        hopiHari.adicionarAresta(150.0, "Spleshi", "Parangole");

        hopiHari.adicionarAresta(1000.0, "Rio Bravo", "Entrada");
        hopiHari.adicionarAresta(1000.0, "Entrada", "Rio Bravo");


        String continuar;
        do {

            System.out.println("\n\nBem-vindo ao GPS 'Aventura Rápida' - Edição Hopi Hari!");
            System.out.println("-----------------------------------------------------");
            System.out.println("Atrações disponíveis para navegar:");

            // Lista todos os locais para o usuário
            for (int i = 0; i < hopiHari.getVertices().size(); i++) {
                System.out.println("-> " + hopiHari.getVertices().get(i).getDado());
            }
            System.out.println("-----------------------------------------------------");

            System.out.print("Digite o seu local de Partida: ");
            String inicio = scanner.nextLine();

            // Pergunta o destino
            System.out.print("Digite onde você quer ir: ");
            String fim = scanner.nextLine();

            // Verifica se os locais digitados existem
            if (hopiHari.getVertice(inicio) == null || hopiHari.getVertice(fim) == null) {
                System.out.println("\nErro: Local de partida ou destino inválido.");
                System.out.println("Por favor, digite um nome exatamente como aparece na lista.");
            } else {
                // Se ambos os locais existem, chama o algoritmo de busca
                hopiHari.encontraCaminhoMaisCurto(inicio, fim);
            }
            System.out.println("\n-----------------------------------------------------");
            System.out.print("Deseja fazer uma nova consulta? (Digite 'S' para continuar ou 'N' para fechar): ");
            continuar = scanner.nextLine();
        } while (continuar.equalsIgnoreCase("S"));

        System.out.println("\nFinalizando progama...");
        scanner.close();
    }
}
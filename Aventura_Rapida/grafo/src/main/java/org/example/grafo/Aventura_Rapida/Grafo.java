package org.example.grafo.Aventura_Rapida;
import java.util.*;

public class Grafo<TIPO> {

    // A lista principal que guarda TODOS os Vértices (locais) do seu parque.
    private ArrayList<Vertice<TIPO>> vertices;
    // A lista principal que guarda TODAS as Arestas (caminhos) do seu parque.
    private ArrayList<Aresta<TIPO>> arestas;
    private Grafo<TIPO> thi;

    //Contrutor:
    public Grafo() {
        this.vertices = new ArrayList<>();
        this.arestas = new ArrayList<>();
    }

    //     METODOS:
    public void adicionarVertice(TIPO dado) {
        Vertice<TIPO> novoVertice = new Vertice<>(dado);
        this.vertices.add(novoVertice);
    }

    public void adicionarAresta(Double peso, TIPO dadoInicio, TIPO dadoFim) {
        Vertice<TIPO> inicio = getVertice(dadoInicio);
        Vertice<TIPO> fim = getVertice(dadoFim);
        //Cria o novo objeto Aresta (o caminho) com o peso e os vértices
        Aresta<TIPO> aresta = new Aresta<>(peso, inicio, fim);
        inicio.adicionarArestaSaida(aresta);
        fim.adicionarArestaEntrada(aresta);
        //Guarda a aresta na lista principal "arestas" do grafo
        this.arestas.add(aresta);
    }

    public Vertice<TIPO> getVertice(TIPO dado) {
        Vertice<TIPO> verticeEncontrado = null;
        for (int i = 0; i < this.vertices.size(); i++) {
            //Pega o vértice na posição 'i' da lista
            Vertice<TIPO> verticeAtual = this.vertices.get(i);
            //Compara o NOME (dado) do vértice atual com o NOME que estamos procurando, e converte o tipo do dado de generico para String
            String nomeVertice = String.valueOf(verticeAtual.getDado());
            String nomeProcurado = String.valueOf(dado);
            if (nomeVertice.equalsIgnoreCase(nomeProcurado)) {
                verticeEncontrado = verticeAtual;
                break;
            }
        }
        return verticeEncontrado;
    }

     //Retorna a lista de todos os vértices (pontos de interesse) do grafo.
     //(Este foi o método que adicionamos para corrigir o erro
    public ArrayList<Vertice<TIPO>> getVertices() {
        return this.vertices;
    }

     //O "CÉREBRO" DO GPS: Encontra o caminho mais curto (menor peso/distância)
     //entre dois vértices usando o Algoritmo de Dijkstra.

    public void encontraCaminhoMaisCurto(TIPO dadoInicio, TIPO dadoFim) {
        Vertice<TIPO> inicio = this.getVertice(dadoInicio);
        Vertice<TIPO> fim = this.getVertice(dadoFim);

        //Estrutura de dados para auxiliar o algoritmo
        Map<Vertice<TIPO>, Double> distancias = new HashMap<>(); //Armazena a menor distancia do inicio até cada vertice
        Map<Vertice<TIPO>, Vertice<TIPO>> predecessores = new HashMap<>();//Armazena o passo anterior no caminho mais curto

        PriorityQueue<Vertice<TIPO>> filaPrioridade = new PriorityQueue<>(Comparator.comparingDouble(distancias::get));
        Set<Vertice<TIPO>> visitados = new HashSet<>();

        // Inicialização: Define todas as distâncias como "infinitas"
        int totalDeVertices = this.vertices.size();

        for (int i = 0; i < totalDeVertices; i++) {
            Vertice<TIPO> v = this.vertices.get(i);
            distancias.put(v, Double.MAX_VALUE);
        }

        // A distância do ponto de partida para ele mesmo é 0
        distancias.put(inicio, 0.0);
        filaPrioridade.add(inicio);

        //O algoritmo processa a fila até encontrar o destino ou a fila esvaziar
        while (!filaPrioridade.isEmpty()) {
            Vertice<TIPO> atual = filaPrioridade.poll();

            //Aqui ele preenche o vertice visitado com a variavel atual e continua
            if (visitados.contains(atual)) {
                continue;
            }
            visitados.add(atual);

            if (atual.equals(fim)) break;//Usando o equals para verificar se o vertice atual ja é o q esta procurando
            //Verifica os vizinhos do vértice atual
            List<Aresta<TIPO>> arestasDeSaida = atual.getArestasSaida();
            int totalDeArestas = arestasDeSaida.size();

            for (int i = 0; i < totalDeArestas; i++) {
                Aresta<TIPO> aresta = arestasDeSaida.get(i);
                Vertice<TIPO> vizinho = aresta.getFim();

                double novaDistancia = distancias.get(atual) + aresta.getPeso();

                if (novaDistancia < distancias.get(vizinho)) {
                    distancias.put(vizinho, novaDistancia);
                    predecessores.put(vizinho, atual);
                    filaPrioridade.add(vizinho);
                }
            }
        }
        imprimirCaminho(predecessores, inicio, fim, distancias);
    }

    // Método auxiliar para reconstruir e imprimir o caminho final
    public void imprimirCaminho(Map<Vertice<TIPO>, Vertice<TIPO>> predecessores, Vertice<TIPO> inicio, Vertice<TIPO> fim, Map<Vertice<TIPO>, Double> distancias) {
        if (distancias.get(fim) == Double.MAX_VALUE) {
            System.out.println("\nNão foi possível encontrar um caminho de " + inicio.getDado() + " até " + fim.getDado());
            return;
        }
        LinkedList<Vertice<TIPO>> caminho = new LinkedList<>();
        for (Vertice<TIPO> passo = fim; passo != null; passo = predecessores.get(passo)) {
            caminho.addFirst(passo);
        }

        // Imprime o resultado
        System.out.println("\nO melhor caminho de '" + inicio.getDado() + "' para '" + fim.getDado() + "' é:");
        for (int i = 0; i < caminho.size(); i++) {
            System.out.print(caminho.get(i).getDado());
            if (i < caminho.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println("\nDistância total: " + String.format("%.1f", distancias.get(fim)) + " metros.");
    }
}

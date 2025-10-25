package org.example.grafo.Aventura_Rapida;

import com.sun.source.tree.BreakTree;

import java.util.ArrayList;

/*
 * classe vertice representa os vertices do projeto
 * como se fosse os endereços
 * */
public class Vertice<TIPO> {

    // No seu projeto, será o NOME do local (ex: "Roda Gigante")
    private TIPO dado;

    // É uma lista que guarda todos os CAMINHOS (Arestas) que CHEGAM neste Vértice.
    private ArrayList<Aresta<TIPO>> arestasEntrada;

    // É uma lista que guarda todos os CAMINHOS (Arestas) que SAEM deste Vértice.
    private ArrayList<Aresta<TIPO>> arestasSaida;


    //Construtor
    public Vertice(TIPO valor) {

        //o atributo da classe recebe o "valor" o nome do local
        this.dado = valor;

        // Cria uma nova lista vazia para guardar os caminhos de entrada
        this.arestasEntrada = new ArrayList<Aresta<TIPO>>();

        // Cria uma nova lista vazia para guardar os caminhos de saída
        this.arestasSaida = new ArrayList<Aresta<TIPO>>();
    }


    //       METODOS

    //Metodo q retorna o nome do local:
    public TIPO getDado() {
        return dado;
    }


    //Metodo para alterar o nome do local
    public void setDado(TIPO dado) {
        this.dado = dado;
    }

    // Metodo q retorna a lista COMPLETA de caminhos que CHEGAM aqui
    public ArrayList<Aresta<TIPO>> getArestasEntrada() {
        return arestasEntrada;
    }

    //Metodo q permite substituir a lista de caminhos de entrada
    public void setArestasEntrada(ArrayList<Aresta<TIPO>> arestasEntrada) {
        this.arestasEntrada = arestasEntrada;
    }

    // Método para ADICIONAR UM CAMINHO (Aresta) na lista de caminhos que CHEGAM
    public void adicionarArestaEntrada(Aresta<TIPO> aresta) {
        this.arestasEntrada.add(aresta);
    }


    // Método para ADICIONAR UM CAMINHO (Aresta) na lista de caminhos que SAEM
    public void adicionarArestaSaida(Aresta<TIPO> aresta) {
        this.arestasSaida.add(aresta);
    }

    // Metodo q retorna a lista completa de caminhos q saem daqui:
    public ArrayList<Aresta<TIPO>> getArestasSaida() {
        return arestasSaida;
    }

}

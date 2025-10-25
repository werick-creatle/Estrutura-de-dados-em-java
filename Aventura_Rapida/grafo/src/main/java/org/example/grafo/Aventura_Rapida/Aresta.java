package org.example.grafo.Aventura_Rapida;

/*
 * Classe aresta representa o caminho, é a linha entre os vertices
 */
public class Aresta<TIPO> {

    // No seu projeto, isso representa a DISTÂNCIA (ex: 50.0 metros)
    private Double peso;

    // Guarda o Vértice de onde o caminho COMEÇA.
    private Vertice<TIPO> inicio;

    // Guarda o Vértice onde o caminho TERMINA.
    private Vertice<TIPO> fim;


    //Contrutor:
    public Aresta(Double peso, Vertice<TIPO> inicio, Vertice<TIPO> fim) {
        this.peso = peso;
        this.inicio = inicio;
        this.fim = fim;
    }

    //Metodos gaters e seters

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Vertice<TIPO> getInicio() {
        return inicio;
    }

    public void setInicio(Vertice<TIPO> inicio) {
        this.inicio = inicio;
    }

    public Vertice<TIPO> getFim() {
        return fim;
    }

    public void setFim(Vertice<TIPO> fim) {
        this.fim = fim;
    }
}

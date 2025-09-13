package com.mycompany.projetografos;

import com.mycompany.projetografos.Aresta;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Grafo {
    private List<Vertice> vertices;
    private List<Aresta> arestas;
    private boolean direcionado;
    private boolean ponderado;

    public Grafo(boolean direcionado, boolean ponderado) {
        this.vertices = new ArrayList<>();
        this.arestas = new ArrayList<>();
        this.direcionado = direcionado;
        this.ponderado = ponderado;
    }

    public boolean validarVertice(String nome) {
        return buscarVertice(nome) != null;
    }

    public void addVertice(String nome) {
        if (validarVertice(nome)) {
            System.out.println("Vértice '" + nome + "' já existe.");
            return;
        }
        vertices.add(new Vertice(nome));
    }

    public Vertice buscarVertice(String nome) {
        for (Vertice v : vertices) {
            if (v.getValor().equals(nome)) return v;
        }
        return null;
    }

    public void addAresta(String origemNome, String destinoNome, int peso) {
        Vertice origem = buscarVertice(origemNome);
        Vertice destino = buscarVertice(destinoNome);

        if (origem == null || destino == null) {
            System.out.println("Origem ou destino não encontrados. Aresta não criada.");
            return;
        }

        int pesoFinal = ponderado ? peso : 1;
        arestas.add(new Aresta(origem, destino, pesoFinal));
    }

    public void addAresta(String origemNome, String destinoNome) {
        addAresta(origemNome, destinoNome, 1);
    }

    public void mostrarVertices() {
        System.out.println("Vértices:");
        for (Vertice v : vertices) {
            System.out.println(" - " + v.getValor());
        }
    }

    public void mostrarArestas() {
        System.out.println("Arestas:");
        for (Aresta a : arestas) {
            System.out.println(" - " + a);
        }
    }

    public void mostrarGrafo() {
        mostrarVertices();
        System.out.println();
        mostrarArestas();
        System.out.println();
        mostrarMatrizAdjacente();
        System.out.println();
        mostrarListaAdjacente();
    }

    public void removerVertice(String nome) {
        Vertice v = buscarVertice(nome);
        if (v == null) {
            System.out.println("Vértice não encontrado.");
            return;
        }

        for (Aresta a : arestas) {
            if (a.getOrigem().equals(v) || a.getDestino().equals(v)) {
                System.out.println("Não foi possível remover: vértice ligado a alguma aresta.");
                return;
            }
        }

        vertices.remove(v);
        System.out.println("Vértice '" + nome + "' removido.");
    }

    public void removerAresta(String origemNome, String destinoNome) {
        Iterator<Aresta> it = arestas.iterator();
        boolean removida = false;
        while (it.hasNext()) {
            Aresta a = it.next();
            boolean ida = a.getOrigem().getValor().equals(origemNome) && a.getDestino().getValor().equals(destinoNome);
            boolean volta = a.getOrigem().getValor().equals(destinoNome) && a.getDestino().getValor().equals(origemNome);
            if (ida || (!direcionado && volta)) {
                it.remove();
                removida = true;
                break;
            }
        }
        if (removida) System.out.println("Aresta removida.");
        else System.out.println("Aresta não encontrada.");
    }

    public void mostrarMatrizAdjacente() {
        int n = vertices.size();
        if (n == 0) {
            System.out.println("Não há vértices para montar a matriz.");
            return;
        }

        int[][] matriz = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) matriz[i][j] = 0;
        }

        for (Aresta a : arestas) {
            int i = vertices.indexOf(a.getOrigem());
            int j = vertices.indexOf(a.getDestino());
            if (i == -1 || j == -1) continue;
            matriz[i][j] = a.getPeso();
            if (!direcionado) {
                matriz[j][i] = a.getPeso();
            }
        }

        System.out.println("Matriz de Adjacência:");
        System.out.print("    ");
        for (Vertice v : vertices) System.out.printf("%5s", v.getValor());
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%4s", vertices.get(i).getValor());
            for (int j = 0; j < n; j++) {
                System.out.printf("%5d", matriz[i][j]);
            }
            System.out.println();
        }
    }

    public void mostrarListaAdjacente() {
        if (vertices.isEmpty()) {
            System.out.println("Não há vértices para montar a lista.");
            return;
        }

        System.out.println("Lista de Adjacência:");
        for (Vertice v : vertices) {
            StringBuilder sb = new StringBuilder();
            sb.append(v.getValor()).append(" -> [");
            List<String> adj = new ArrayList<>();

            for (Aresta a : arestas) {

                if (a.getOrigem().equals(v)) {
                    String item = a.getDestino().getValor();
                    if (ponderado) item += " (peso: " + a.getPeso() + ")";
                    adj.add(item);
                }

                if (!direcionado && a.getDestino().equals(v)) {
                    String item = a.getOrigem().getValor();
                    if (ponderado) item += " (peso: " + a.getPeso() + ")";
                    if (!adj.contains(item)) adj.add(item);
                }
            }

            sb.append(String.join(", ", adj));
            sb.append("]");
            System.out.println(sb.toString());
        }
    }
}
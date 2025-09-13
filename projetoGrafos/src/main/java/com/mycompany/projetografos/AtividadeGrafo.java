package com.mycompany.projetografos;

public class AtividadeGrafo {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(true, true);

        grafo.addVertice("A");
        grafo.addVertice("B");
        grafo.addVertice("C");

        grafo.addAresta("A", "B", 5);
        grafo.addAresta("B", "C", 2);

        grafo.mostrarGrafo();

        System.out.println("\n--- Exemplo grafo não direcionado e não ponderado ---");
        Grafo g2 = new Grafo(false, false);
        g2.addVertice("X");
        g2.addVertice("Y");
        g2.addVertice("Z");

        g2.addAresta("X", "Y");
        g2.addAresta("Y", "Z");

        g2.mostrarGrafo();
    }
}
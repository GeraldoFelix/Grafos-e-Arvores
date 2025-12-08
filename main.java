package Atividade1;

import java.sql.SQLOutput;

public class main {
    static void main() {
        Grafo grafo = new Grafo();


        // o mais dificil
        grafo.addVertice("A");
        grafo.addVertice("B");
        grafo.addVertice("C");
        grafo.addVertice("D");
        grafo.addVertice("E");
        grafo.addVertice("F");
        grafo.addVertice("G");
        grafo.addVertice("H");
        grafo.addVertice("I");
        grafo.addVertice("J");
        grafo.addVertice("K");
        grafo.addVertice("L");
        grafo.addVertice("M");
        grafo.addVertice("N");
        grafo.addVertice("O");

        grafo.addLigacao("A", "B");
        grafo.addLigacao("A", "H");
        grafo.addLigacao("A", "J");

        grafo.addLigacao("B", "A");
        grafo.addLigacao("B", "E");
        grafo.addLigacao("B", "F");
        grafo.addLigacao("B", "I");

        grafo.addLigacao("C", "D");
        grafo.addLigacao("C", "G");
        grafo.addLigacao("C", "M");

        grafo.addLigacao("D", "C");
        grafo.addLigacao("D", "F");
        grafo.addLigacao("D", "O");

        grafo.addLigacao("E", "B");
        grafo.addLigacao("E", "K");
        grafo.addLigacao("E", "N");

        grafo.addLigacao("F", "B");
        grafo.addLigacao("F", "D");
        grafo.addLigacao("F", "J");
        grafo.addLigacao("F", "L");

        grafo.addLigacao("G", "C");
        grafo.addLigacao("G", "I");
        grafo.addLigacao("G", "M");

        grafo.addLigacao("H", "A");
        grafo.addLigacao("H", "N");
        grafo.addLigacao("H", "J");

        grafo.addLigacao("I", "C");
        grafo.addLigacao("I", "G");
        grafo.addLigacao("I", "M");

        grafo.addLigacao("J", "A");
        grafo.addLigacao("J", "F");
        grafo.addLigacao("J", "H");

        grafo.addLigacao("K", "E");
        grafo.addLigacao("K", "L");
        grafo.addLigacao("K", "O");

        grafo.addLigacao("L", "B");
        grafo.addLigacao("L", "F");
        grafo.addLigacao("L", "K");
        grafo.addLigacao("L", "O");

        grafo.addLigacao("M", "C");
        grafo.addLigacao("M", "G");
        grafo.addLigacao("M", "I");
        grafo.addLigacao("M", "N");

        grafo.addLigacao("N", "E");
        grafo.addLigacao("N", "H");
        grafo.addLigacao("N", "M");

        grafo.addLigacao("O", "D");
        grafo.addLigacao("O", "K");
        grafo.addLigacao("O", "L");

        BFS caminhoBFS = new BFS(grafo);
        DFS caminhoDFS = new DFS(grafo);

        if ((caminhoBFS.Appbfs("A", "O").size() < caminhoDFS.Appdfs("A", "O").size())){
            System.out.println("O algoritmo de BFS é o mais adequado");
            System.out.println((caminhoBFS.Appbfs("A", "O")));
        } else if ((caminhoDFS.Appdfs("A", "O").size() < caminhoBFS.Appbfs("A", "O").size())) {
            System.out.println("O algoritmo de DFS é o mais adequado");
            System.out.println((caminhoDFS.Appdfs("A", "O")));
        } else {
            System.out.println("Possume o mesmo caminho");
            System.out.println((caminhoBFS.Appbfs("A", "O")));
        }
    }
}

package Atividade1;

public class main2 {
    static void main2() {

        Grafo grafo = new Grafo();

        grafo.addVertice("R1");
        grafo.addVertice("R2");
        grafo.addVertice("R3");
        grafo.addVertice("R4");
        grafo.addVertice("R5");
        grafo.addVertice("R6");
        grafo.addVertice("R7");
        grafo.addVertice("R8");
        grafo.addVertice("R9");
        grafo.addVertice("R10");
        grafo.addVertice("R11");
        grafo.addVertice("R12");
        grafo.addVertice("R13");
        grafo.addVertice("R14");
        grafo.addVertice("R15");

        grafo.addLigacao("R1", "R2");
        grafo.addLigacao("R1", "R9");
        grafo.addLigacao("R1", "R14");
        grafo.addLigacao("R1", "R15");

        grafo.addLigacao("R2", "R3");
        grafo.addLigacao("R2", "R4");
        grafo.addLigacao("R2", "R6");

        grafo.addLigacao("R3", "R4");
        grafo.addLigacao("R3", "R14");

        grafo.addLigacao("R4", "R5");
        grafo.addLigacao("R4", "R7");

        grafo.addLigacao("R5", "R6");
        grafo.addLigacao("R5", "R8");

        grafo.addLigacao("R6", "R7");
        grafo.addLigacao("R6", "R10");

        grafo.addLigacao("R7", "R8");
        grafo.addLigacao("R7", "R11");

        grafo.addLigacao("R8", "R9");
        grafo.addLigacao("R8", "R12");

        grafo.addLigacao("R9", "R13");

        grafo.addLigacao("R10", "R11");
        grafo.addLigacao("R10", "R15");

        grafo.addLigacao("R11", "R12");

        grafo.addLigacao("R12", "R13");

        grafo.addLigacao("R13", "R14");

        grafo.addLigacao("R14", "R15");

        // Remoção de todas as ligações de R14 por causa do alto trafego como diz na questão!!!!!!!!!!!
        grafo.getAdja().get("R1").remove("R14");
        grafo.getAdja().get("R3").remove("R14");
        grafo.getAdja().get("R13").remove("R14");
        grafo.getAdja().get("R15").remove("R14");
        grafo.getAdja().get("R14").clear();

        BFS bfs = new BFS(grafo);
        DFS dfs = new DFS(grafo);

        var caminhoBFS = bfs.Appbfs("R15", "R13");
        var caminhoDFS = dfs.Appdfs("R15", "R13");

        if (caminhoBFS.size() < caminhoDFS.size()) {
            System.out.println("O algoritmo mais adequado é o BFS.");
            System.out.println("Caminho: " + caminhoBFS);
        } else if (caminhoDFS.size() < caminhoBFS.size()) {
            System.out.println("O algoritmo mais adequado é o DFS.");
            System.out.println("Caminho: " + caminhoDFS);
        } else {
            System.out.println("Ambos encontraram caminhos de mesmo tamanho.");
            System.out.println("Caminho: " + caminhoBFS);
        }

    }
}

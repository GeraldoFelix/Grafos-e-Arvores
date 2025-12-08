package Atividade1;

import java.util.*;

public class BFS {
    private Grafo grafo;

    public BFS(Grafo grafo) {
        this.grafo = grafo;
    }

    public List<String> Appbfs(String inicio, String fim) {
        Map<String, List<String>> adj = grafo.getAdja();

        Queue<String> fila = new LinkedList<>();
        Set<String> visitado = new HashSet<>();
        Map<String, String> pai = new HashMap<>();

        fila.add(inicio);
        visitado.add(inicio);
        pai.put(inicio, null);

        while (!fila.isEmpty()) {
            String atual = fila.poll();

            if (atual.equals(fim)) {
                break;
            }

            for (String v : adj.get(atual)) {
                if (!visitado.contains(v)) {
                    visitado.add(v);
                    fila.add(v);
                    pai.put(v, atual);
                }
            }
        }

        List<String> caminho = new ArrayList<>();
        String atual = fim;

        while (atual != null) {
            caminho.add(atual);
            atual = pai.get(atual);
        }

        Collections.reverse(caminho);
        return caminho;

    }
}

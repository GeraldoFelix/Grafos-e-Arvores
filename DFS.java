package Atividade1;

import java.util.*;

public class DFS {
    private Grafo grafo;

    public DFS(Grafo grafo) {
        this.grafo = grafo;
    }

    public List<String> Appdfs(String inicio, String fim) {

        Map<String, List<String>> adja = grafo.getAdja();

        Stack<String> pilha = new Stack<>();
        Set<String> visitado = new HashSet<>();
        Map<String, String> pai = new HashMap<>();

        pilha.push(inicio);
        visitado.add(inicio);
        pai.put(inicio, null);

        while (!pilha.isEmpty()) {
            String atual = pilha.pop();

            if (atual.equals(fim))
                break;

            for (String v : adja.get(atual)) {
                if (!visitado.contains(v)) {
                    visitado.add(v);
                    pilha.push(v);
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
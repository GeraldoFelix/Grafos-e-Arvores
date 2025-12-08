package Atividade1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grafo {

    private Map<String, List<String>> adja;

    public Grafo () {
        adja = new HashMap<>();
    }

    public void addVertice(String vertice) {
        adja.putIfAbsent(vertice, new ArrayList<>());
    }

    public void addLigacao(String vertice1, String vertice2) {
        addVertice(vertice1);
        addVertice(vertice2);

        adja.get(vertice1).add(vertice2);
        adja.get(vertice2).add(vertice1);
    }

    public List<String> getVizinho(String vertice) {
        return adja.get(vertice);
    }

    public Map<String, List<String>> getAdja() {
        return adja;
    }
}

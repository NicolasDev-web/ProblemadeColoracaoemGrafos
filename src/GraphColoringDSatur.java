import java.util.*;

public class GraphColoringDSatur {
    private int[] colors;
    private int numColors;
    private List<Integer> coloringOrder;
    private Graph graph;

    public GraphColoringDSatur(Graph G) {
        this.graph = G;
        int V = G.V();
        colors = new int[V];
        Arrays.fill(colors, 0); // 0 indica vértice não colorido
        numColors = 0;
        coloringOrder = new ArrayList<>();

        List<Integer> uncolored = new ArrayList<>();
        for (int v = 0; v < V; v++) {
            uncolored.add(v);
        }

        // Primeiro vértice a ser escolhido: o de maior grau
        int firstVertex = -1;
        int maxDegree = -1;
        for (int v = 0; v < V; v++) {
            if (G.degree(v) > maxDegree) {
                maxDegree = G.degree(v);
                firstVertex = v;
            }
        }

        // Colore o primeiro vértice com a cor 1
        colors[firstVertex] = 1;
        numColors = 1;
        uncolored.remove(Integer.valueOf(firstVertex));
        coloringOrder.add(firstVertex);

        // Enquanto houver vértices não coloridos
        while (!uncolored.isEmpty()) {
            int bestVertex = -1;
            int maxSat = -1;
            int bestDegree = -1;

            // Para cada vértice não colorido, calcula a saturação (DS)
            for (int v : uncolored) {
                int sat = getSaturation(v);
                int deg = G.degree(v);
                
                // Escolhe o de maior saturação
                // Desempate: o de maior grau
                if (sat > maxSat) {
                    maxSat = sat;
                    bestDegree = deg;
                    bestVertex = v;
                } else if (sat == maxSat) {
                    if (deg > bestDegree) {
                        bestDegree = deg;
                        bestVertex = v;
                    }
                }
            }

            // Descobre as cores já usadas pelos vizinhos do vértice escolhido
            Set<Integer> neighborColors = new HashSet<>();
            for (int w : G.adj(bestVertex)) {
                if (colors[w] != 0) {
                    neighborColors.add(colors[w]);
                }
            }

            // Encontra a menor cor disponível (guloso)
            int c = 1;
            while (neighborColors.contains(c)) {
                c++;
            }

            // Atribui a cor encontrada
            colors[bestVertex] = c;
            if (c > numColors) {
                numColors = c;
            }
            uncolored.remove(Integer.valueOf(bestVertex));
            coloringOrder.add(bestVertex);
        }
    }

    // Calcula o Grau de Saturação: o número de cores distintas na vizinhança
    private int getSaturation(int v) {
        Set<Integer> distinctColors = new HashSet<>();
        for (int w : graph.adj(v)) {
            if (colors[w] != 0) {
                distinctColors.add(colors[w]);
            }
        }
        return distinctColors.size();
    }

    public int[] getColors() {
        return colors;
    }

    public int getNumColors() {
        return numColors;
    }

    public List<Integer> getColoringOrder() {
        return coloringOrder;
    }
}

import java.util.List;

public class Main {
    private static final String[] ESTADOS = {
        "AC", "AL", "AM", "AP", "BA", "CE", "DF", "ES", "GO", "MA", 
        "MG", "MS", "MT", "PA", "PB", "PE", "PI", "PR", "RJ", "RN", 
        "RO", "RR", "RS", "SC", "SE", "SP", "TO"
    };

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Por favor, informe o caminho do arquivo de entrada.");
            System.out.println("Exemplo: java Main ../dados/brasil.txt");
            return;
        }

        String filename = args[0];
        In in = new In(filename);
        Graph G = new Graph(in);

        System.out.println("====== LISTA DE ADJACÊNCIA ======");
        for (int v = 0; v < G.V(); v++) {
            System.out.print(v + " (" + ESTADOS[v] + "): ");
            for (int w : G.adj(v)) {
                System.out.print(w + " (" + ESTADOS[w] + ") ");
            }
            System.out.println();
        }
        System.out.println();

        GraphColoringDSatur dsatur = new GraphColoringDSatur(G);
        
        System.out.println("====== ORDEM DE COLORAÇÃO ======");
        List<Integer> order = dsatur.getColoringOrder();
        int[] colors = dsatur.getColors();
        for (int v : order) {
            System.out.println(v + " (" + ESTADOS[v] + ") -> Cor " + colors[v]);
        }
        System.out.println();

        System.out.println("====== CORES DOS ESTADOS (RESULTADO FINAL) ======");
        for (int v = 0; v < G.V(); v++) {
            System.out.println(ESTADOS[v] + ": Cor " + colors[v]);
        }
        System.out.println();

        System.out.println("Total de cores utilizadas: " + dsatur.getNumColors());
        System.out.println();

        System.out.println("====== VALIDAÇÃO DA COLORAÇÃO ======");
        boolean valid = true;
        for (int v = 0; v < G.V(); v++) {
            for (int w : G.adj(v)) {
                if (colors[v] == colors[w]) {
                    System.out.println("CONFLITO ENCONTRADO: " + ESTADOS[v] + " e " + ESTADOS[w] + " possuem a mesma cor (" + colors[v] + ").");
                    valid = false;
                }
            }
        }

        if (valid) {
            System.out.println("A coloração é VÁLIDA. Nenhum estado vizinho compartilha a mesma cor.");
        } else {
            System.out.println("A coloração é INVÁLIDA devido a conflitos.");
        }

        System.out.println("\nIniciando interface gráfica...");
        GraphVisualization.showWindow(G, colors, dsatur.getNumColors(), ESTADOS);
    }
}

import javax.swing.*;
import java.awt.*;

public class GraphVisualization extends JPanel {
    private Graph graph;
    private int[] colors;
    private int numColors;
    private String[] estados;
    
    // Paleta de cores para desenhar os vértices (Coloração)
    private Color[] colorPalette = {
        Color.LIGHT_GRAY, // 0 não utilizado
        new Color(255, 100, 100), // 1 - Vermelho
        new Color(100, 255, 100), // 2 - Verde
        new Color(100, 150, 255), // 3 - Azul
        new Color(255, 255, 100), // 4 - Amarelo
        new Color(255, 150, 255), // 5 - Magenta
        new Color(100, 255, 255), // 6 - Ciano
        Color.ORANGE, Color.PINK, Color.DARK_GRAY
    };

    public GraphVisualization(Graph graph, int[] colors, int numColors, String[] estados) {
        this.graph = graph;
        this.colors = colors;
        this.numColors = numColors;
        this.estados = estados;
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int V = graph.V();
        int width = getWidth();
        int height = getHeight();
        int centerX = width / 2;
        int centerY = height / 2 + 20;
        int radius = Math.min(width, height) / 2 - 60;

        // Calcula a posição de cada nó em formato circular
        int[] xPos = new int[V];
        int[] yPos = new int[V];

        for (int i = 0; i < V; i++) {
            double angle = 2 * Math.PI * i / V - Math.PI / 2; // Começa no topo
            xPos[i] = centerX + (int) (radius * Math.cos(angle));
            yPos[i] = centerY + (int) (radius * Math.sin(angle));
        }

        // Desenha as arestas
        g2d.setColor(new Color(200, 200, 200));
        g2d.setStroke(new BasicStroke(1.5f));
        for (int v = 0; v < V; v++) {
            for (int w : graph.adj(v)) {
                if (v < w) { // Desenha cada aresta apenas uma vez
                    g2d.drawLine(xPos[v], yPos[v], xPos[w], yPos[w]);
                }
            }
        }

        // Desenha os vértices (estados)
        int nodeSize = 40;
        g2d.setStroke(new BasicStroke(2.0f));
        for (int i = 0; i < V; i++) {
            int c = colors[i];
            if (c < colorPalette.length) {
                g2d.setColor(colorPalette[c]);
            } else {
                g2d.setColor(Color.BLACK);
            }
            g2d.fillOval(xPos[i] - nodeSize/2, yPos[i] - nodeSize/2, nodeSize, nodeSize);
            
            g2d.setColor(Color.DARK_GRAY);
            g2d.drawOval(xPos[i] - nodeSize/2, yPos[i] - nodeSize/2, nodeSize, nodeSize);
            
            // Desenha o texto (Sigla do Estado)
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(estados[i]);
            int textHeight = fm.getAscent();
            g2d.drawString(estados[i], xPos[i] - textWidth/2, yPos[i] + textHeight/4);
        }

        // Informações no painel superior
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Coloração do Mapa do Brasil (DSatur)", 20, 30);
        g2d.setFont(new Font("Arial", Font.PLAIN, 16));
        g2d.drawString("Total de cores utilizadas: " + numColors, 20, 60);

        // Legenda
        int legendX = 20;
        int legendY = 90;
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.drawString("Legenda:", legendX, legendY);
        for(int i = 1; i <= numColors; i++) {
            legendY += 25;
            g2d.setColor(colorPalette[i]);
            g2d.fillRect(legendX, legendY - 12, 15, 15);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(legendX, legendY - 12, 15, 15);
            g2d.drawString("Cor " + i, legendX + 25, legendY);
        }
    }

    public static void showWindow(Graph graph, int[] colors, int numColors, String[] estados) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Visualização do Grafo de Estados - Brasil");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new GraphVisualization(graph, colors, numColors, estados));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

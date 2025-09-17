/**
 * Configuration class to store simulation parameters.
 */
public class SimulationConfig {

    private int totalPopulation = 1000;  // Total population size
    private int initialClever = 1;       // Number of 'C' (clever) people
    private int initialWise = 0;         // Number of 'W' (wise) people
    private int initialDumb = 999;       // Number of 'D' (dumb) people

    private boolean drawGraph = true;    // Whether to draw the graph
    private boolean debug = false;       // Whether to print debug statements

    // Getter and Setter methods for configuration options

    public int getTotalPopulation() {
        return totalPopulation;
    }

    public void setTotalPopulation(int totalPopulation) {
        this.totalPopulation = totalPopulation;
    }

    public int getInitialClever() {
        return initialClever;
    }

    public void setInitialClever(int initialClever) {
        this.initialClever = initialClever;
    }

    public int getInitialWise() {
        return initialWise;
    }

    public void setInitialWise(int initialWise) {
        this.initialWise = initialWise;
    }

    public int getInitialDumb() {
        return initialDumb;
    }

    public void setInitialDumb(int initialDumb) {
        this.initialDumb = initialDumb;
    }

    public boolean isDrawGraph() {
        return drawGraph;
    }

    public void setDrawGraph(boolean drawGraph) {
        this.drawGraph = drawGraph;
    }

    public boolean isDebug() {
        return debug;
    }

    public void setDebug(boolean debug) {
        this.debug = debug;
    }
}
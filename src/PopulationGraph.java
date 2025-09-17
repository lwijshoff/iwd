import basis.Fenster;
import basis.Stift;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles the graphical display of population changes over time.
 */
public class PopulationGraph {

    private final List<int[]> cPoints = new ArrayList<>();
    private final List<int[]> dPoints = new ArrayList<>();
    private final List<int[]> wPoints = new ArrayList<>();

    private final int canvasSize = 720;

    /**
     * Records the population counts and converts them into canvas coordinates.
     *
     * @param step     Current simulation step.
     * @param maxSteps Total number of steps.
     * @param cCount   Count of 'C' individuals.
     * @param dCount   Count of 'D' individuals.
     * @param wCount   Count of 'W' individuals.
     * @param maxPop   Total population size.
     */
    public void record(int step, int maxSteps, int cCount, int dCount, int wCount, int maxPop) {
        cPoints.add(toCanvasCoords(step, maxSteps, cCount, maxPop));
        dPoints.add(toCanvasCoords(step, maxSteps, dCount, maxPop));
        wPoints.add(toCanvasCoords(step, maxSteps, wCount, maxPop));
    }

    /**
     * Converts simulation data to pixel-based canvas coordinates.
     */
    private int[] toCanvasCoords(int step, int maxSteps, int count, int maxPop) {
        int x = (int) ((step / (double) maxSteps) * canvasSize);
        int y = canvasSize - (int) ((count / (double) maxPop) * canvasSize);
        return new int[]{x, y};
    }

    /**
     * Renders the graph using the collected population data.
     */
    public void draw() {
        Fenster fenster = new Fenster("Population Graph", canvasSize, canvasSize);
        Stift pen = new Stift(fenster);
        fenster.setzeHintergrundFarbe(Color.WHITE);

        drawLine(pen, cPoints, Color.RED);   // 'C' - red
        drawLine(pen, dPoints, Color.BLUE);  // 'D' - blue
        drawLine(pen, wPoints, Color.GREEN); // 'W' - green
    }

    /**
     * Draws a continuous line connecting all the points in a population list.
     */
    private void drawLine(Stift pen, List<int[]> points, Color color) {
        if (points.size() < 2) return;
        pen.setzeFarbe(color);

        int[] prev = points.get(0);
        for (int i = 1; i < points.size(); i++) {
            int[] curr = points.get(i);
            moveTo(pen, prev[0], prev[1]);
            pen.runter();
            moveTo(pen, curr[0], curr[1]);
            pen.hoch();
            prev = curr;
        }
    }

    /**
     * Moves the pen to the specified coordinates.
     */
    private void moveTo(Stift pen, double zielX, double zielY) {
        pen.bewegeBis(zielX, zielY);
    }
}
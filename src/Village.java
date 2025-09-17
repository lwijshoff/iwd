import java.util.*;

/**
 * Represents the simulation of a village where people can change state
 * between C (clever), D (dumb), and W (wise) through interaction.
 */
public class Village {

    private String[] people;  // Array to store the population
    private final Random random = new Random();
    private final PopulationGraph graph = new PopulationGraph();
    private final SimulationConfig config;

    /**
     * Constructor to initialize the village with a configuration.
     *
     * @param config Simulation configuration
     */
    public Village(SimulationConfig config) {
        this.config = config;
        // Initialize the population array with the correct size
        this.people = new String[config.getTotalPopulation()];
    }

    /**
     * Initializes the village population based on the configuration.
     * Sets the correct number of 'C', 'W', and 'D' people.
     */
    public void init() {
        int totalInitial = config.getInitialClever() + config.getInitialWise() + config.getInitialDumb();

        // Case 1: If the totalInitial exceeds the total population size
        if (totalInitial > config.getTotalPopulation()) {
            // Throw an error because we cannot allocate more people than the available slots
            throw new IllegalArgumentException("Total initial persons exceed total population. " +
                    "Total initial persons: " + totalInitial + " , Total population: " + config.getTotalPopulation());
        }

        // Case 2: If the totalInitial is less than the total population size
        // The remaining spots will be filled with 'D' (dumb) people
        if (totalInitial < config.getTotalPopulation()) {
            // Optionally, print a message indicating that the remaining population is being filled with 'D' (dumb)
            if (config.isDebug()) {
                System.out.println("Warning: Total initial persons (" + totalInitial + ") is less than total population (" +
                        config.getTotalPopulation() + "). Filling the remaining slots with 'D' (dumb) people.");
            }
        }

        // Initialize the population array with the correct size
        people = new String[config.getTotalPopulation()];

        // Initialize all people as 'D' (dumb) first
        Arrays.fill(people, "D");

        // Set the specified number of 'C' (clever) and 'W' (wise) people
        int cleverCount = config.getInitialClever();
        int wiseCount = config.getInitialWise();

        // First fill with clever people
        for (int i = 0; i < cleverCount; i++) {
            people[i] = "C";
        }

        // Then fill with wise people
        for (int i = cleverCount; i < cleverCount + wiseCount; i++) {
            people[i] = "W";
        }

        // Optionally, print the initial state (if debugging is enabled)
        if (config.isDebug()) {
            System.out.println("Village initialized with " + config.getTotalPopulation() + " people: ");
            System.out.println(cleverCount + " 'C' (clever), " +
                    wiseCount + " 'W' (wise), " +
                    (config.getTotalPopulation() - cleverCount - wiseCount) + " 'D' (dumb).");
        }
    }


    /**
     * Converts a person at a given index to a specified type.
     *
     * @param arr The array of people.
     * @param index Index to convert.
     * @param type Type to convert to ("C", "W", or "D").
     */
    public static void convert(String[] arr, int index, String type) {
        if (!type.equals("C") && !type.equals("W") && !type.equals("D")) {
            throw new IllegalArgumentException("Type must be 'C', 'W', or 'D'");
        }
        arr[index] = type;
    }

    /**
     * Simulates a meeting between two random people and updates their states.
     *
     * @param index1 Index of the first person.
     * @param index2 Index of the second person.
     */
    public void meet(int index1, int index2) {
        String p1 = people[index1];
        String p2 = people[index2];

        if (p1.equals("C") && p2.equals("D")) {
            convert(people, index2, "C");
        } else if (p1.equals("D") && p2.equals("C")) {
            convert(people, index1, "C");
        } else if (p1.equals("C") && p2.equals("C")) {
            convert(people, index1, "W");
            convert(people, index2, "W");
        } else if (p1.equals("C") && p2.equals("W")) {
            convert(people, index1, "W");
        }
    }

    /**
     * Simulates a single interaction step.
     */
    public void simulateStep() {
        int index1 = random.nextInt(people.length);
        int index2 = random.nextInt(people.length);
        if (index1 != index2) meet(index1, index2);
    }

    /**
     * Runs the full simulation and triggers the graph drawing (if enabled).
     */
    public void run() {
        init();
        int maxSteps = 20000;

        for (int step = 0; step < maxSteps; step++) {
            simulateStep();

            if (step % 500 == 0) {
                int cCount = 0, dCount = 0, wCount = 0;
                for (String p : people) {
                    switch (p) {
                        case "C" -> cCount++;
                        case "D" -> dCount++;
                        case "W" -> wCount++;
                    }
                }

                // Record the data points for the graph
                graph.record(step, maxSteps, cCount, dCount, wCount, people.length);

                // Print debug information if enabled
                if (config.isDebug()) {
                    System.out.printf("Step %5d -> C: %d, D: %d, W: %d%n", step, cCount, dCount, wCount);
                }
            }
        }

        // Draw the graph if enabled
        if (config.isDrawGraph()) {
            graph.draw();
            System.out.println("\nSimulation complete! Graph rendered.");
        }
    }
}
/**
 * Main entry point for running the village simulation.
 *
 * This class initializes a simulation configuration (`SimulationConfig`), which includes
 * settings for the total population, the number of initial people of different types
 * (clever, wise, dumb), and simulation behavior such as whether to draw a graph or
 * enable debug output.
 *
 * After configuring the simulation, it creates a `Village` object with the given configuration
 * and runs the simulation by calling the `run()` method. The simulation tracks the evolution of
 * the population based on interactions between the different types of people and updates
 * the village state accordingly.
 *
 * The configuration is customizable, allowing you to control:
 * - Total population size
 * - Number of 'C' (clever), 'W' (wise), and 'D' (dumb) people at the start
 * - Whether the simulation graph should be drawn (C: red, D: blue, W: green)
 * - Whether debug information should be printed during the simulation
 *
 * Example usage:
 * - Set total population to 1000
 * - Set 10 clever, 20 wise, and 970 dumb people initially
 * - Optionally, choose to enable or disable graph drawing and debug prints
 */
public class Main {
    public static void main(String[] args) {
        // Create a configuration object with customized settings
        SimulationConfig config = new SimulationConfig();
        config.setTotalPopulation(1000);  // Total population size
        config.setInitialClever(10);      // Initial number of 'C' people
        config.setInitialWise(20);        // Initial number of 'W' people
        config.setInitialDumb(970);       // Initial number of 'D' people
        config.setDrawGraph(true);       // Disable graph drawing
        config.setDebug(true);           // Disable debug printing

        // Pass the configuration to the Village constructor
        Village village = new Village(config);

        // Run the simulation
        village.run();
    }
}
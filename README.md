# Idiots won't die

This project simulates the evolution of a population in a village, where the population consists of three types of people: clever (`C`), wise (`W`), and dumb (`D`). The simulation tracks how these people interact and change their characteristics over time. The main goal of the simulation is to observe how the population changes based on these interactions.

## Overview

The simulation consists of a `Main` class that initializes the simulation with a customizable configuration and runs the village simulation by creating a `Village` object. The population interacts step by step, where people of different types meet and potentially change their characteristics:

* **Clever** (`C`) people can influence **Dumb** (`D`) people to become clever.
* **Clever** people may turn into **Wise** (`W`) people after interacting with each other.
* **Wise** people are immune to further changes.

The simulation can run for a user-defined number of steps, and it provides a graph of the population's evolution over time.

## Features

* **Customizable Population**: You can specify the total population and the number of clever, wise, and dumb people at the start of the simulation.
* **Interactive Population Changes**: People interact with each other, and based on the interaction rules, they change from one type to another.
* **Graph Visualization**: The population counts (clever, wise, and dumb) are visualized on a graph, with each group represented by a different color:

    * **Clever** people are shown in **red**.
    * **Dumb** people are shown in **blue**.
    * **Wise** people are shown in **green**.
* **Debug Information**: Optional debug printing shows the current state of the simulation at various points.
* **Flexible Configuration**: The simulation behavior, including the number of simulation steps, population size, and whether to draw the graph, can be easily adjusted.

## Requirements

* **Java**: This project is written in Java and requires Java 8 or higher to run.

## Configuration

The simulation is highly customizable through the `SimulationConfig` class. The key configurable parameters are:

* **Total Population**: The total number of people in the village.
* **Initial Clever People**: The number of people who start as clever (`C`).
* **Initial Wise People**: The number of people who start as wise (`W`).
* **Initial Dumb People**: The number of people who start as dumb (`D`).
* **Max Steps**: The number of steps for which the simulation should run.
* **Draw Graph**: Whether to visualize the population changes in a graph.
* **Debug Output**: Whether to enable debug printing during the simulation.

### Example Usage

```java
public class Main {
    public static void main(String[] args) {
        // Create a configuration object with customized settings
        SimulationConfig config = new SimulationConfig();
        config.setTotalPopulation(1000);  // Total population size
        config.setInitialClever(10);      // Initial number of 'C' people
        config.setInitialWise(20);        // Initial number of 'W' people
        config.setInitialDumb(970);       // Initial number of 'D' people
        config.setDrawGraph(true);        // Enable graph drawing
        config.setDebug(true);            // Enable debug printing

        // Pass the configuration to the Village constructor
        Village village = new Village(config);

        // Run the simulation
        village.run();
    }
}
```

In this example:

* The total population is set to 1000 people.
* 10 clever, 20 wise, and 970 dumb people start the simulation.
* Graph drawing is enabled, and debug output is printed.

### Adjusting Simulation Settings

You can modify the settings in `SimulationConfig` to customize the simulation:

* **Set Total Population**: `config.setTotalPopulation(1000);`
* **Set Initial Numbers of People**:

    * `config.setInitialClever(10);`
    * `config.setInitialWise(20);`
    * `config.setInitialDumb(970);`
* **Enable/Disable Graph Drawing**: `config.setDrawGraph(true);`
* **Enable/Disable Debug Output**: `config.setDebug(true);`

## How It Works

### `Village` Class

The `Village` class contains the main logic of the simulation. It manages the population of people and the rules that govern their interactions:

* **Meetings**: Randomly selected people meet and interact according to the simulation rules.
* **Population Evolution**: The population evolves based on interactions, with clever people turning others into clever ones or wise people as per the defined rules.
* **Graphing**: The state of the population is plotted on a graph, showing how the number of clever, wise, and dumb people changes over time.

### `SimulationConfig` Class

The `SimulationConfig` class allows for flexible customization of the simulation parameters, including:

* Total population size
* Initial distribution of people (clever, wise, dumb)
* Number of simulation steps
* Whether or not to draw a graph and print debug information

### `Main` Class

The `Main` class serves as the entry point of the program, initializing the configuration and running the simulation.

## Running the Simulation

To run the simulation:

1. Clone or download the project.
2. Compile and run the `Main` class.
3. Modify the configuration as needed to adjust the simulation's behavior.

```bash
javac Main.java Village.java SimulationConfig.java PopulationGraph.java
java Main
```

## Conclusion

This simulation provides an interactive and visual way to observe how different types of people interact in a closed population. You can experiment with different initial configurations and settings to see how the population evolves and how the graph changes over time.
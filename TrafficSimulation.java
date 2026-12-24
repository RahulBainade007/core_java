
public class Main {
    public static void main(String[] args) {
        // Launch the JavaFX application
        TrafficVisualization.main(args);
    }
}

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TrafficSimulation {
    private List<Vehicle> vehicles;
    private List<TrafficSignal> signals;
    private Random random;

    public TrafficSimulation() {
        vehicles = new ArrayList<>();
        signals = new ArrayList<>();
        random = new Random();

        // Initialize traffic signals
        signals.add(new TrafficSignal("Signal 1", 30, 60)); // Green time: 30s, Red time: 60s
        signals.add(new TrafficSignal("Signal 2", 40, 50)); // Green time: 40s, Red time: 50s

        // Initialize vehicles
        for (int i = 0; i < 10; i++) {
            vehicles.add(new Vehicle("Vehicle " + (i + 1), random.nextInt(50) + 10)); // Speed between 10-60 km/h
        }
    }

    public void simulate() {
        for (TrafficSignal signal : signals) {
            signal.adjustTiming(vehicles.size()); // Adjust signal timings based on traffic density
        }

        for (Vehicle vehicle : vehicles) {
            vehicle.move();
            System.out.println(vehicle.getName() + " is moving at " + vehicle.getSpeed() + " km/h");
        }

        System.out.println("--- Simulation Step Complete ---");
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public List<TrafficSignal> getSignals() {
        return signals;
    }
}

public class Vehicle {
    private String name;
    private int speed; // Speed in km/h

    public Vehicle(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public void move() {
        // Simulate vehicle movement
        System.out.println(name + " is moving at " + speed + " km/h");
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }
}

public class TrafficSignal {
    private String name;
    private int greenTime; // Green time in seconds
    private int redTime;   // Red time in seconds

    public TrafficSignal(String name, int greenTime, int redTime) {
        this.name = name;
        this.greenTime = greenTime;
        this.redTime = redTime;
    }

    public void adjustTiming(int trafficDensity) {
        // Adjust signal timings based on traffic density
        if (trafficDensity > 5) {
            greenTime += 10; // Increase green time for heavy traffic
            redTime -= 10;   // Decrease red time
        } else {
            greenTime -= 10; // Decrease green time for light traffic
            redTime += 10;   // Increase red time
        }

        System.out.println(name + ": Green Time = " + greenTime + "s, Red Time = " + redTime + "s");
    }

    public String getName() {
        return name;
    }

    public int getGreenTime() {
        return greenTime;
    }

    public int getRedTime() {
        return redTime;
    }
}

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TrafficVisualization extends Application {
    private TrafficSimulation simulation;

    @Override
    public void start(Stage stage) {
        simulation = new TrafficSimulation();

        // Create UI components
        Text title = new Text("Smart Traffic Management System");
        Button simulateButton = new Button("Simulate Traffic");
        Text output = new Text();

        // Handle button click
        simulateButton.setOnAction(e -> {
            simulation.simulate();
            output.setText("Simulation step completed. Check console for details.");
        });

        // Layout
        VBox layout = new VBox(10, title, simulateButton, output);
        Scene scene = new Scene(layout, 400, 200);

        // Set up stage
        stage.setTitle("Traffic Simulation");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
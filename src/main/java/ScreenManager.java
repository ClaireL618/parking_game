/*
PROGRAM NAME: ScreenManager.java

SUMMARY: Manages multiple screens in the Parking Simulator game

DATE: January 5 2026

DESCRIPTION:
Handles adding, storing, and displaying multiple screens. 
Only one screen is visible at a time. Screens are stored in a HashMap with a string key 
for easy access. Provides methods to add screens and switch between them while keeping 
other screens hidden.
*/ 
 
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import java.util.HashMap;
import java.util.Map;


//ScreenManager is responsible for managing multiple screens. Only one screen is visible at a time 
public class ScreenManager {
    
    // Holds all screens stacked on top of each other
    private final StackPane root = new StackPane(); 
    // HashMap that stores screens by a name  
    private final Map<String, Node> screens = new HashMap<>();

    /*
    Summary: Returns the root StackPane containing all screens.
    Description: Provides access to the StackPane that holds all added screens. 
    Returns:
        StackPane : The root StackPane containing all screens.
    */ 
    public StackPane getRoot() {
        return root;
    }

    /*
    Summary: Adds a new screen to the manager.
    Description: Stores the given screen in the HashMap 
                 The screen is hidden by default 
    Parameters:
        name : String
            The identifier used to reference the screen later 
        screen : Node
            The node/screen to add 
    */ 

    public void addScreen(String name, Node screen) {
        // Store the screen in the HashMap 
        screens.put(name, screen);
        // Add the screen to the StackPane
        root.getChildren().add(screen);
        // Hide the screen by default 
        screen.setVisible(false);
    }

    /*
    Summary: Displays a screen and hides all others.
    Description: Hides all screens, then shows the screen 
                associated with the given name and brings it to the front.
    Parameters: 
        name : String
            The name of the screen to display.
    */

    public void show(String name) {
        // Hide all screens
        screens.values().forEach(screen -> screen.setVisible(false));
        // Retrieve the requested screen
        Node screen = screens.get(name);
        // Make screen visible and bring it to the front
        if (screen != null) {
            screen.setVisible(true);
            screen.toFront();
        }
    }
}

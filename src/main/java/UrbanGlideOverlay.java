/*
PROGRAM NAME: UrbanGlideOverlay.java

SUMMARY: Displays the vehicle selection (garage) screen in the Parking Simulator game

DATE: January 5 2026

DESCRIPTION:
Allows the player to choose a vehicle for the game. It provides interactive buttons for 
each vehicle (Redline Ranger, Urban Glide, Titan Hauler, Suncrest Breeze) and a back button to return to the start screen. 
*/

import javafx.scene.control.Button;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Rectangle;



public class UrbanGlideOverlay extends StackPane { 
    
     /* 
    Summary: Creates the Urban Glide garage/vehicle selection screen 
    Description: Initializes the vehicle selection buttons, a "Select" button, and a "Back" button. 
        Configures button positions, hover effects, click actions, and shadow styling. 
    Parameters:
        manager : ScreenManager
            Handles switching between different screens in the game.
        game : ParkingGame
            Provides access to the current game, including vehicle selection.
    */ 

    public UrbanGlideOverlay(ScreenManager manager, ParkingGame game) {
        
        setPrefSize(953, 536);
        setVisible(false);    
        setStyle(
    "-fx-background-color: rgba(0, 0, 0, 0.6);"
        );
        // --- Garage Screen Background ---- 
        Image urbanGlideBackground = new Image("Garage/UrbanGlide Background.png",  953, 536, true, false);
        ImageView imageViewUrbanGlideBackground = new ImageView(urbanGlideBackground); 

        DropShadow garageScreenShadow = new DropShadow();
        // Customize the shadow properties
        garageScreenShadow.setColor(Color.web("#4e574fff"));
        garageScreenShadow.setOffsetX(3.0);
        garageScreenShadow.setOffsetY(3.0);
        garageScreenShadow.setRadius(0);
        garageScreenShadow.setBlurType(BlurType.GAUSSIAN);

        //------Redline Ranger Button -------- 
        Image redlineRangerIcon = new Image("Garage/red truck.png", 70, 70, true, false);
        Button redlineRangerButton = new Button();  
        
        makeButton(redlineRangerButton, redlineRangerIcon, "redlineRanger", manager, game); 
        
        //Set position 
        redlineRangerButton.setTranslateX(-200); 
        redlineRangerButton.setTranslateY(175); 



        //------Urban Glide Button -------- 
        Image urbanGlideIcon = new Image("Garage/UrbanGlide.png", 70, 70, true, false);
        Button urbanGlideButton = new Button(); 
        
        makeButton (urbanGlideButton, urbanGlideIcon, "urbanGlide", manager, game); 
        //Set position 
        urbanGlideButton.setTranslateX(-100); 
        urbanGlideButton.setTranslateY(175); 
    
        //------Titan Hauler Button -------- 
        Image titanHaulerIcon = new Image("Garage/TitanHauler.png", 70, 70, true, false);
        Button titanHaulerButton = new Button(); 
        
        makeButton(titanHaulerButton, titanHaulerIcon, "titanHauler", manager, game); 
        
        //Set position 
        titanHaulerButton.setTranslateX(0); 
        titanHaulerButton.setTranslateY(175); 

        
        //------Suncrest Breeze Button -------- 
        Image suncrestBreezeIcon = new Image("Garage/SuncrestBreeze.png", 70, 70, true, false);
        Button suncrestBreezeButton = new Button(); 
        
        makeButton(suncrestBreezeButton, suncrestBreezeIcon, "suncrestBreeze", manager, game); 
        
        //Set position 
        suncrestBreezeButton.setTranslateX(100); 
        suncrestBreezeButton.setTranslateY(175); 

          //------Select Button -------- 
        Image selectIcon = new Image("Buttons/Select Button.png", 60, 60, false, false);
        Button selectButton = new Button(); 
        
        //Set style (shape, color) of select button 
        selectButton.setShape(rVehicle());
        selectButton.setMaxSize(60,60);
        selectButton.setGraphic(new ImageView(selectIcon));
        selectButton.setStyle("-fx-background-color: #abdb47;"); 

        // Apply the effect to the button
        selectButton.setEffect(garageScreenShadow);
        
        //Set position 
        selectButton.setTranslateX(200); 
        selectButton.setTranslateY(175); 
        
        //If cursor is on button, change to darker color 
        selectButton.setOnMouseEntered((MouseEvent e) -> {
            selectButton.setStyle("-fx-background-color: #80a137ff;"); 
        }); 
        //If cursor is not on button, change to normal color 
        selectButton.setOnMouseExited((MouseEvent e) -> {
            selectButton.setStyle("-fx-background-color: #abdb47;");
        });
        //If button is pressed, change to level select screen 
         selectButton.setOnAction(e -> {
            manager.show("levelSelect"); 
        }); 

         //------Back Button -------- 
        Image backIcon = new Image("Buttons/Back Button.png", 70, 70, false, false);

        Button backButton = new Button(); 
        //Set style (shape, color) of back button 
        backButton.setShape(new Circle(200));
        backButton.setMaxSize(70,70);
        backButton.setGraphic(new ImageView(backIcon));
        backButton.setStyle("-fx-background-color: #677367;"); 

        // Apply the effect to the button
        backButton.setEffect(garageScreenShadow); 
        //Set position 
        backButton.setTranslateX(370); 
        backButton.setTranslateY(-200); 

        //If cursor is on button, change to darker color 
        backButton.setOnMouseEntered((MouseEvent e) -> {
            backButton.setStyle("-fx-background-color: #525a52ff;"); 
        });
        //If cursor is not on button, change to normal color 
        backButton.setOnMouseExited((MouseEvent e) -> {
            backButton.setStyle("-fx-background-color: #677367;");
        });
        //If button is pressed, change to start screen 
         backButton.setOnAction(e -> {
            manager.show("start"); 
        }); 
        
        getChildren().addAll(imageViewUrbanGlideBackground, redlineRangerButton, urbanGlideButton, titanHaulerButton, suncrestBreezeButton, selectButton, backButton);

    } 
    /*
    Summary: Creates vehicle selection button 
    Description: Configures the button shape, size, graphic, hover effects, and click action.
                When clicked, the button selects the corresponding vehicle in the game and
                changes to the vehicle info screen 
    Parameters:
        vehicleButton : Button
            The button to configure 
        vehicleIcon : Image
            The image to display on the button 
        vehicleName : String
            The name of the vehicle the button represents 
        manager : ScreenManager
            Manages screen transitions between menu and game 
        game : ParkingGame
            Provides access to vehicle selection and current game  
    */ 

    private void makeButton(Button vehicleButton, Image vehicleIcon, String vehicleName, ScreenManager manager, ParkingGame game) { 
        //Set style (shape, color) of vehicle button 
        vehicleButton.setShape(rVehicle());
        vehicleButton.setMaxSize(65,65);
        vehicleButton.setGraphic(new ImageView(vehicleIcon));
        vehicleButton.setStyle("-fx-background-color: #abdb47;"); 

        // Apply the effect to the button
        vehicleButton.setEffect(vehiclesShadow());
        
        //If cursor is on button, change to darker color 
        vehicleButton.setOnMouseEntered((MouseEvent e) -> {
            vehicleButton.setStyle("-fx-background-color: #80a137ff;");
        });
        //If cursor is not on button, change to normal color 
        vehicleButton.setOnMouseExited((MouseEvent e) -> {
            vehicleButton.setStyle("-fx-background-color: #abdb47;");
        }); 
        //If button is pressed, change to selected vehicle info screen 
        vehicleButton.setOnAction(e -> {
            if (vehicleName == "redlineRanger"){ 
                game.selectVehicle(0);
                manager.show ("redlineRanger"); 
            } 
            if (vehicleName == "urbanGlide"){ 
                game.selectVehicle(1);
                manager.show ("urbanGlide"); 
            }
            if (vehicleName == "titanHauler"){ 
                game.selectVehicle(2);
                manager.show ("titanHauler"); 
            }
            if (vehicleName == "suncrestBreeze"){ 
                game.selectVehicle(3);
                manager.show ("suncrestBreeze"); 
            }
        }); 

    }

    /*
    Summary: Creates a standardized DropShadow effect for vehicle buttons.
    Description: Configures a Gaussian DropShadow with fixed color, offsets, and blur radius.
                This shadow is applied to all vehicle buttons for consistent visuals.
    Returns:
        DropShadow : A DropShadow object to be applied to a vehicle button 
    */

     private DropShadow vehiclesShadow(){ 
        // Customize the shadow properties 
        DropShadow LevelsShadow = new DropShadow();
        // Customize the shadow properties
        LevelsShadow.setColor(Color.web("#56615a"));
        LevelsShadow.setOffsetX(3.0);
        LevelsShadow.setOffsetY(3.0);
        LevelsShadow.setRadius(0);
        LevelsShadow.setBlurType(BlurType.GAUSSIAN);

        return LevelsShadow; 
    }
    /*
    Summary: Creates a rectangle shape for vehicle selection buttons 
    Description: Configures a rectangle with rounded corners to use as the button shape 
    Returns:
        Rectangle : A rectangle with rounded corners to be used as the button shape 
    */ 

     private Rectangle rVehicle(){ 
        //Set rectangle properties for vehicle select button  
        Rectangle rVehicle = new Rectangle(70,70); 
         // set rounded corners
        rVehicle.setArcHeight(20);
        rVehicle.setArcWidth(20);

        return rVehicle; 
    } 
}

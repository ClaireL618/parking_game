/*
PROGRAM NAME: SettingsOverlay.java

SUMMARY: Displays the settings screen in the Parking Simulator game 

DATE: January 5 2026

DESCRIPTION:
Allows the player to adjust game settings, such as the volume of background music.
Includes buttons to view instructions and return to the start screen, as well as a volume slider.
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
import javafx.scene.control.Slider;


public class SettingsOverlay extends StackPane { 
    /*
        Summary: Constructs the SettingsOverlay screen.
        Description: Sets up the background, labels, buttons, and volume slider.
                     Buttons include "Instructions" to go to the instructions screen
                     and "Back" to go to the start screen. 
        Parameters:
            manager : ScreenManager 
                The screen manager that handles switching between screens.
            game : ParkingGame
                The main game, used to access the background music and other game data.
    */

    public SettingsOverlay(ScreenManager manager, ParkingGame game) {
        
        setPrefSize(953, 536);
        setVisible(false);    
        setStyle(
    "-fx-background-color: rgba(0, 0, 0, 0.6);"
        );
        // --- Start Screen Background ---- 
        Image settingsBackground = new Image("Levels/Screen Background.png",  953, 536, true, false);
        ImageView imageViewSettingsBackground = new ImageView(settingsBackground); 

        DropShadow SettingsScreenShadow = new DropShadow();
        // Customize the shadow properties
        SettingsScreenShadow.setColor(Color.web("#4e574fff"));
        SettingsScreenShadow.setOffsetX(3.0);
        SettingsScreenShadow.setOffsetY(3.0);
        SettingsScreenShadow.setRadius(0);
        SettingsScreenShadow.setBlurType(BlurType.GAUSSIAN);

        //Instructions Button 
        Image instructionsIcon = new Image("Buttons/Settings/Instructions Button.png", 250, 250, true, false);

        Button instructionsButton = new Button(); 
        Rectangle rInstructions = new Rectangle(400,50); 
         // set rounded corners
        rInstructions.setArcHeight(20);
        rInstructions.setArcWidth(20);

        //Set style (shape, color) of instructions button 
        instructionsButton.setShape(rInstructions);
        instructionsButton.setMaxSize(380,50);
        instructionsButton.setGraphic(new ImageView(instructionsIcon));
        instructionsButton.setStyle("-fx-background-color: #2e968d;"); 

        // Apply the effect to the button
        instructionsButton.setEffect(SettingsScreenShadow);
        //Set position 
        instructionsButton.setTranslateY(80); 
        instructionsButton.setTranslateX(0); 

        //If cursor is on button, change to darker color 
        instructionsButton.setOnMouseEntered((MouseEvent e) -> {
        instructionsButton.setStyle("-fx-background-color: #216d67ff;");
        });
        //If cursor is not on button, change to normal color 
        instructionsButton.setOnMouseExited((MouseEvent e) -> {
            instructionsButton.setStyle("-fx-background-color: #2e968d;");
        });
        //If button is pressed, change to instructions screen 
         instructionsButton.setOnAction(e -> {
            manager.show("instructions"); 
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
        backButton.setEffect(SettingsScreenShadow);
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
        
       
        // --- Volume Label ---- 
        Image volumeLabel = new Image("Labels/Volume.png",  400, 400, true, false);
        ImageView imageViewVolume= new ImageView(volumeLabel); 

          // --- Settings Label ---- 
        Image settingsLabel = new Image("Labels/Settings.png",  400, 400, true, false);
        ImageView imageViewSettings= new ImageView(settingsLabel); 

        imageViewSettings.setTranslateX(0); 
        imageViewSettings.setTranslateY(-80); 
        
        // --- Volume Slider ---
        Slider volumeSlider = new Slider(0, 1, game.getBackgroundMusic().getVolume());
        volumeSlider.setMaxWidth(260); 
        volumeSlider.setTranslateY(-4);
        volumeSlider.setTranslateX(30);

        // Bind slider to background music volume
        game.getBackgroundMusic().volumeProperty().bind(volumeSlider.valueProperty());
       
        getChildren().addAll(imageViewSettingsBackground, instructionsButton, imageViewSettings, imageViewVolume, backButton, volumeSlider);

    } 
}

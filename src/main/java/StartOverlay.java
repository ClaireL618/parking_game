/*
PROGRAM NAME: StartOverlay.java

SUMMARY: Displays the start screen in the Parking Simulator game 

DATE: January 5 2026

DESCRIPTION:
Provides the main menu for the game, including buttons for Play, Garage, Levels, and Settings.
Includes the game title and a background image. All buttons have hover effects and are linked
to corresponding screens. 
*/ 

import javafx.animation.RotateTransition;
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
import javafx.util.Duration; 


public class StartOverlay extends StackPane {
     /*
        Summary: Constructs the StartOverlay screen 
        Description: Sets up the background, title, and interactive buttons for Play, Garage, Levels,
                     and Settings. Buttons have hover effects, DropShadow effects, and change to
                     the screens when pressed 
        Parameters:
            manager : ScreenManager
                The screen manager that handles switching between screens 
            game : ParkingGame
                The main game object, used to get the current level for the play button 
    */

    public StartOverlay(ScreenManager manager, ParkingGame game) {
        
        setPrefSize(953, 536);
        setVisible(true);    
        setStyle(
    "-fx-background-color: rgba(0, 0, 0, 0.6);"
        );
        //Start Screen Background 
        Image startBackground = new Image("Levels/Start Background.png",  953, 536, true, false);
        ImageView imageViewStartBackground = new ImageView(startBackground); 
        // Start Screen Title 
        Image startTitle = new Image("Labels/Title.png",  500, 500, true, false);
        ImageView imageViewstartTitle = new ImageView(startTitle); 
        
        //Rocking Animation for Title 
        RotateTransition rock = new RotateTransition(Duration.seconds(1), imageViewstartTitle);
        rock.setFromAngle(-5);
        rock.setToAngle(5);
        rock.setCycleCount(RotateTransition.INDEFINITE);
        rock.setAutoReverse(true);
        rock.play(); // start animation 
        
        //Set position 
        imageViewstartTitle.setTranslateX(-30); 
        imageViewstartTitle.setTranslateY(-100); 
        
        DropShadow StartScreenShadow = new DropShadow();
        // Customize the shadow properties
        StartScreenShadow.setColor(Color.web("#4e574fff"));
        StartScreenShadow.setOffsetX(3.0);
        StartScreenShadow.setOffsetY(3.0);
        StartScreenShadow.setRadius(0);
        StartScreenShadow.setBlurType(BlurType.GAUSSIAN);

        //------Play Button -------- 
        Image playIcon = new Image("Buttons/Start/Play Button.png", 150, 150, true, false);

        Button playButton = new Button(); 
        Rectangle rPlay = new Rectangle(400,100); 
         //Set rounded corners
        rPlay.setArcHeight(100);
        rPlay.setArcWidth(150);

        //Set style (shape, color) of play button 
        playButton.setShape(rPlay);
        playButton.setMaxSize(180,65);
        playButton.setGraphic(new ImageView(playIcon));
        playButton.setStyle("-fx-background-color: #abdb47;"); 

        // Apply the effect to the button
        playButton.setEffect(StartScreenShadow);
        
        //Set position 
        playButton.setTranslateY(20); 
        playButton.setTranslateX(-20); 

        //If cursor is on button, change to darker color 
        playButton.setOnMouseEntered((MouseEvent e) -> {
            playButton.setStyle("-fx-background-color: #789930ff;");
        });
        //If cursor is not on button, change to normal color 
        playButton.setOnMouseExited((MouseEvent e) -> {
            playButton.setStyle("-fx-background-color: #abdb47;");
        });
        //If button is pressed, change to game screen 
        playButton.setOnAction(e -> {
            int currentLevel = game.getCurrentLevel(); 
            game.selectLevel(currentLevel); 
            manager.show("game");       
        }); 
       
       // ----- Garage Menu Button --------- 
       Image garageIcon = new Image("Buttons/Start/Garage Button.png", 120, 120, true, false);

        Button garageButton = new Button(); 
        Rectangle rGarage = new Rectangle(400,100); 
         // set rounded corners
        rGarage.setArcHeight(100);
        rGarage.setArcWidth(150);

        //Set style (shape, color) of garage button 
        garageButton.setShape(rGarage);
        garageButton.setMaxSize(144,52);
        garageButton.setGraphic(new ImageView(garageIcon));
        garageButton.setStyle("-fx-background-color: #39bbaf;"); 


        // Apply the effect to the button
        garageButton.setEffect(StartScreenShadow);
        //Set position 
        garageButton.setTranslateX(-200); 
        garageButton.setTranslateY(20); 
        
        //If cursor is on button, change to darker color 
        garageButton.setOnMouseEntered((MouseEvent e) -> {
            garageButton.setStyle("-fx-background-color: #2c887fff;");
        });
        //If cursor is not on button, change to normal color 
        garageButton.setOnMouseExited((MouseEvent e) -> {
            garageButton.setStyle("-fx-background-color: #39bbaf;");
        });
        //If button is pressed, change to first vehicle option in vehicle select screen (redline ranger)
        garageButton.setOnAction(e -> {
            manager.show("redlineRanger"); 
        }); 

        // ------ Levels Button Icon ----- 
        Image levelsIcon = new Image("Buttons/Start/Level Button.png", 110, 110, true, false);

        Button levelsButton = new Button(); 
        Rectangle rLevels = new Rectangle(400,100); 
         // set rounded corners
        rLevels.setArcHeight(100);
        rLevels.setArcWidth(150);
        
        //Set style (shape, color) of levels button 
        levelsButton.setShape(rLevels);
        levelsButton.setMaxSize(100,52);
        levelsButton.setGraphic(new ImageView(levelsIcon));
        levelsButton.setStyle("-fx-background-color: #8ea834;"); 

        // Apply the effect to the button
        levelsButton.setEffect(StartScreenShadow);
        //Set position 
        levelsButton.setTranslateX(160); 
        levelsButton.setTranslateY(20); 
        //If cursor is on button, change to darker color 
        levelsButton.setOnMouseEntered((MouseEvent e) -> {
            levelsButton.setStyle("-fx-background-color: #72862aff;");
        });
        //If cursor is not on button, change to normal color 
        levelsButton.setOnMouseExited((MouseEvent e) -> {
            levelsButton.setStyle("-fx-background-color: #8ea834;");
        }); 
        //If button is pressed, change to level select screen 
        levelsButton.setOnAction(e -> {
            manager.show("levelSelect"); 
        }); 
        
        //------Settings Button -------- 
        Image settingsIcon = new Image("Buttons/Start/Settings Button.png", 50, 50, false, false);
        
        //Set style (shape, color) of settings button 
        Button settingsButton = new Button(); 
        settingsButton.setShape(new Circle(26));
        settingsButton.setMaxSize(50,50);
        settingsButton.setGraphic(new ImageView(settingsIcon));
        settingsButton.setStyle("-fx-background-color: #39bb8f;"); 


        // Apply the effect to the button
        settingsButton.setEffect(StartScreenShadow);
        //Set position 
        settingsButton.setTranslateY(20); 
        settingsButton.setTranslateX(280); 

        //If cursor is on button, change to darker color 
        settingsButton.setOnMouseEntered((MouseEvent e) -> {
        settingsButton.setStyle("-fx-background-color: #2d9472ff;");
        });
        //If cursor is not on button, change to normal color 
        settingsButton.setOnMouseExited((MouseEvent e) -> {
        settingsButton.setStyle("-fx-background-color: #39bb8f;");
        }); 
        //If button is pressed, change to settings screen 
        settingsButton.setOnAction(e -> {
        manager.show("settings"); 
        }); 
        
        getChildren().addAll(imageViewStartBackground, imageViewstartTitle, garageButton, levelsButton, playButton, settingsButton);

    } 
} 

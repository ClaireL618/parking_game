/*
PROGRAM NAME: LevelFailedOverlay.java

SUMMARY: Displays the level failed screen in the Parking Simulator game 

DATE: January 5 2026

DESCRIPTION:
Appears when the player fails a level. It provides interactive buttons to retry the
level, return to the level select menu, or go back to the start screen. 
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



public class LevelFailedOverlay extends StackPane {
    /*
    Summary: Constructs the Level Failed screen.
    Description: Initializes the background image, failure label, 
    and interactive buttons. Handles user input for retrying the level, 
    the level select menu, or returning to the start screen. 
    Parameters:
        manager : ScreenManager
            Manages screen transitions between menu and game 
        game : ParkingGame
            Provides access to level selection and game 
    */

    public LevelFailedOverlay(ScreenManager manager, ParkingGame game) {
        
        setPrefSize(953, 536);
        setVisible(false);    
        setStyle(
    "-fx-background-color: rgba(0, 0, 0, 0.6);"
        );

        //Level Failed Screen Background 
        Image levelFailedBackground = new Image("Levels/Screen Background.png",  953, 536, true, false);
        ImageView imageViewLevelFailedBackground = new ImageView(levelFailedBackground); 

        DropShadow LevelFailedShadow = new DropShadow();
        //Customize the shadow properties
        LevelFailedShadow.setColor(Color.web("#56615a"));
        LevelFailedShadow.setOffsetX(3.0);
        LevelFailedShadow.setOffsetY(3.0);
        LevelFailedShadow.setRadius(0);
        LevelFailedShadow.setBlurType(BlurType.GAUSSIAN);

        //Retry Button 
        Image retryIcon = new Image("Buttons/Level Failed/Retry Button B.png", 100, 100, false, false);
        //Set style (shape, color) of retry button 
        Button retryButton = new Button(); 
        retryButton.setShape(new Circle(200));
        retryButton.setMaxSize(100,100);
        retryButton.setGraphic(new ImageView(retryIcon));
        retryButton.setStyle("-fx-background-color: #39bbaf;"); 

        // Apply the effect to the button
        retryButton.setEffect(LevelFailedShadow);
        //Set position 
        retryButton.setTranslateY(40); 

        //If cursor is on button, change to darker color 
        retryButton.setOnMouseEntered((MouseEvent e) -> {
            retryButton.setStyle("-fx-background-color: #297e75ff;");
        });
        //If cursor is not on button, change to normal color 
        retryButton.setOnMouseExited((MouseEvent e) -> {
            retryButton.setStyle("-fx-background-color: #39bbaf;");
        });
        //If button is pressed, change to game screen 
        retryButton.setOnAction(e -> {
            int currentLevel = game.getCurrentLevel(); 
            game.selectLevel(currentLevel); 
            manager.show("game");          
        
        }); 

        //Level Menu Button 
        Image menuIcon = new Image("Buttons/Level Failed/Levels Button B.png", 65, 65, true, false);
        //Set style (shape, color) of level menu button 
        Button menuButton = new Button(); 
        menuButton.setShape(new Circle(200));
        menuButton.setMaxSize(95,90);
        menuButton.setGraphic(new ImageView(menuIcon));
        menuButton.setStyle("-fx-background-color: #39bbaf;"); 

        // Apply the effect to the button
        menuButton.setEffect(LevelFailedShadow);
        //Set position 
        menuButton.setTranslateX(-130); 
        menuButton.setTranslateY(40); 
        
        //If cursor is on button, change to darker color 
        menuButton.setOnMouseEntered((MouseEvent e) -> {
            menuButton.setStyle("-fx-background-color: #297e75ff;"); 
        });
        //If cursor is not on button, change to normal color 
        menuButton.setOnMouseExited((MouseEvent e) -> {
            menuButton.setStyle("-fx-background-color: #39bbaf;");
        });
        //If button is pressed, change to level select screen 
        menuButton.setOnAction(e -> {
            manager.show("levelSelect"); 
        }); 

        //Home Button Icon 
        Image homeIcon = new Image("Buttons/Level Failed/Home Button B.png", 80, 80, true, false);

        //Set style (shape, color) of home button 
        Button homeButton = new Button(); 
        homeButton.setShape(new Circle(200));
        homeButton.setMaxSize(80,90);
        homeButton.setGraphic(new ImageView(homeIcon));
        homeButton.setStyle("-fx-background-color: #39bbaf;"); 

        // Apply the effect to the button 
        homeButton.setEffect(LevelFailedShadow);

        //Set button 
        homeButton.setTranslateX(130); 
        homeButton.setTranslateY(40); 

        //If cursor is on button, change to darker color 
        homeButton.setOnMouseEntered((MouseEvent e) -> {
            homeButton.setStyle("-fx-background-color: #297e75ff;");
        });
        //If cursor is not on button, change to normal color 
        homeButton.setOnMouseExited((MouseEvent e) -> {
            homeButton.setStyle("-fx-background-color: #39bbaf;");
        }); 
        //If button is pressed, change to start screen 
        homeButton.setOnAction(e -> {
            manager.show("start"); 
        }); 

        //Level Failed Label 
        Image levelFailedLabel = new Image("Labels/Level Failed.png",  400, 400, true, false);
        ImageView imageViewLevelFailed = new ImageView(levelFailedLabel); 
        
        //Set position 
        imageViewLevelFailed.setTranslateX(0); 
        imageViewLevelFailed.setTranslateY(-80); 
        
        getChildren().addAll(imageViewLevelFailedBackground, retryButton, menuButton, homeButton, imageViewLevelFailed);

    }

}

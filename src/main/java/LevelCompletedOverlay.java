/*
PROGRAM NAME: LevelCompletedOverlay.java

SUMMARY: Displays the level completed screen in the Parking Simulator game 

DATE: January 5 2026

DESCRIPTION:
Screen that appears when the player successfully completes a level. It provides options to proceed
to the next level or retry the current level.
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



public class LevelCompletedOverlay extends StackPane {
    
    /*
    Summary: Constructs the Level Completed screen.
    Description: Initializes the background image, completion label,
    and interactive buttons. Handles user input for advancing to the next level or
    restarting the current level 
    Parameters:
        manager : ScreenManager
            Manages screen transitions between menu and game 
        game : ParkingGame
            Provides access to level selection and game  
    */

    public LevelCompletedOverlay(ScreenManager manager, ParkingGame game) {

        setPrefSize(953, 536);
        setVisible(false);    
        setStyle(
    "-fx-background-color: rgba(0, 0, 0, 0.6);"
        );

        //Level Compelted Screen Background 
        Image levelCompeltedBackground = new Image("Levels/Screen Background.png",  953, 536, true, false);
        ImageView imageViewLevelCompeltedBackground = new ImageView(levelCompeltedBackground); 

        DropShadow LevelCompletedShadow = new DropShadow();
        //Customize the shadow properties
        LevelCompletedShadow.setColor(Color.web("#56615a"));
        LevelCompletedShadow.setOffsetX(3.0);
        LevelCompletedShadow.setOffsetY(3.0);
        LevelCompletedShadow.setRadius(0);
        LevelCompletedShadow.setBlurType(BlurType.GAUSSIAN);

        //Next Level Button 
        Image nextIcon = new Image("Buttons/Level Completed/Next Level Button G.png", 100, 100, false, false);

        //Set style (shape, color) of next level button 
        Button nextButton = new Button(); 
        nextButton.setShape(new Circle(200));
        nextButton.setMaxSize(100,100);
        nextButton.setGraphic(new ImageView(nextIcon));
        nextButton.setStyle("-fx-background-color: #bcd24c;"); 

        //Apply the effect to the button
        nextButton.setEffect(LevelCompletedShadow);

        //Set position 
        nextButton.setTranslateY(40); 
        nextButton.setTranslateX(-50); 
        
        //If cursor is on button, change to darker color 
        nextButton.setOnMouseEntered((MouseEvent e) -> {
            nextButton.setStyle("-fx-background-color: #97a841ff;");
        });
        //If cursor is not on button, change to normal color 
        nextButton.setOnMouseExited((MouseEvent e) -> {
            nextButton.setStyle("-fx-background-color: #bcd24c;");
        }); 
        //If button is pressed, change to game screen (next level)
        nextButton.setOnAction(e -> {
            //Move to next level 
            int nextLevel = game.getCurrentLevel() + 1;  
            //Reset level to 0 once reached the last level 
            if (nextLevel >= 7){ 
                nextLevel = 0; 
            }
            game.selectLevel(nextLevel); 
            manager.show("game"); 
        }); 

        //Retry Button  
        Image retryIcon = new Image("Buttons/Level Completed/Retry Button G.png", 80, 80, true, false);
        //Set style (shape, color) of retry button 
        Button retryButton = new Button(); 
        retryButton.setShape(new Circle(200));
        retryButton.setMaxSize(80,90);
        retryButton.setGraphic(new ImageView(retryIcon));
        retryButton.setStyle("-fx-background-color: #bcd24c;"); 

        // Apply the effect to the button
        retryButton.setEffect(LevelCompletedShadow);

        //Set position 
        retryButton.setTranslateX(80); 
        retryButton.setTranslateY(40); 
        
        //If cursor is on button, change to darker color 
        retryButton.setOnMouseEntered((MouseEvent e) -> {
            retryButton.setStyle("-fx-background-color: #97a841ff;");
        });
        //If cursor is not on button, change to normal color 
        retryButton.setOnMouseExited((MouseEvent e) -> {
            retryButton.setStyle("-fx-background-color: #bcd24c;");
        }); 
        //If button is pressed, change to game screen 
        retryButton.setOnAction(e -> {
            int currentLevel = game.getCurrentLevel(); 
            game.selectLevel(currentLevel); 
            manager.show("game");       
        }); 
        
        //Level Compelted Label 
        Image levelCompletedLabel = new Image("Labels/Level Completed.png",  400, 400, true, false);
        ImageView imageViewLevelCompleted = new ImageView(levelCompletedLabel); 

        //Set position 
        imageViewLevelCompleted.setTranslateX(0); 
        imageViewLevelCompleted.setTranslateY(-80); 
        
        getChildren().addAll(imageViewLevelCompeltedBackground, imageViewLevelCompleted, nextButton, retryButton);

    } 
} 
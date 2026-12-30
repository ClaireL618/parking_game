/*
PROGRAM NAME: LevelSelectOverlay.java

SUMMARY: Displays the level select screen in the Parking Simulator game 

DATE: January 5 2026

DESCRIPTION:
Allows the player to choose a level to play. It provides interactive buttons for each level, 
as well as a back button to return to the start screen. 
*/ 

import javafx.scene.control.Button;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;



public class LevelSelectOverlay extends StackPane {
    /*
    Summary: Constructs the Level Select screen.
    Description: Initializes the background image, level buttons, 
    and back button. Handles user input to select a level or return to the start screen. 
    Parameters:
        manager : ScreenManager
            Manages screen transitions between menu and game 
        game : ParkingGame
            Provides access to level selection and current game 
    */

    public LevelSelectOverlay(ScreenManager manager, ParkingGame game) {
        
        setPrefSize(953, 536);
        setVisible(true);    
        setStyle(
    "-fx-background-color: rgba(0, 0, 0, 0.6);"
        );

        //Level Select Screen Background 
        Image levelSelectBackground = new Image("Levels/Screen Background.png",  953, 536, true, false);
        ImageView imageViewLevelSelectBackground = new ImageView(levelSelectBackground); 



        //------Level 1 Button -------- 
        Image level1Icon = new Image("Labels/Level Numbers/Label L1.png", 65, 65, true, false);
        Button level1Button = new Button(); 
    
        makeButton(level1Button, level1Icon, 1, manager, game); 
        //Set position 
        level1Button.setTranslateX(-225); 
        level1Button.setTranslateY(-25); 


         //------Level 2 Button -------- 
        Image level2Icon = new Image("Labels/Level Numbers/Label L2.png", 65, 65, true, false);
        Button level2Button = new Button(); 
    
        makeButton(level2Button, level2Icon, 2, manager, game); 
        //Set position 
        level2Button.setTranslateX(-75); 
        level2Button.setTranslateY(-25); 

        
         //------Level 3 Button -------- 
        Image level3Icon = new Image("Labels/Level Numbers/Label L3.png", 65, 65, true, false);
        Button level3Button = new Button(); 
    
        makeButton(level3Button, level3Icon, 3, manager, game); 
        //Set position 
        level3Button.setTranslateX(75); 
        level3Button.setTranslateY(-25); 
        
        //------Level 4 Button -------- 
        Image level4Icon = new Image("Labels/Level Numbers/Label L4.png", 65, 65, true, false);
        Button level4Button = new Button(); 
    
        makeButton(level4Button, level4Icon, 4, manager, game); 
        //Set position 
        level4Button.setTranslateX(228); 
        level4Button.setTranslateY(-25); 
        
       //------Level 5 Button -------- 
        Image level5Icon = new Image("Labels/Level Numbers/Label L5.png", 65, 65, true, false);
        Button level5Button = new Button(); 
    
        makeButton(level5Button, level5Icon, 5, manager, game); 
        //Set position 
        level5Button.setTranslateX(-225); 
        level5Button.setTranslateY(108); 

        //------Level 6 Button -------- 
        Image level6Icon = new Image("Labels/Level Numbers/Label L6.png", 65, 65, true, false);
        Button level6Button = new Button(); 
    
        makeButton(level6Button, level6Icon, 6, manager, game); 
        //Set position 
        level6Button.setTranslateX(-75); 
        level6Button.setTranslateY(108); 
        
        //------Level 7 Button -------- 
        Image level7Icon = new Image("Labels/Level Numbers/Label L7.png", 65, 65, true, false);
        Button level7Button = new Button(); 
    
        makeButton(level7Button, level7Icon, 7, manager, game); 
        //Set position 
        level7Button.setTranslateX(75); 
        level7Button.setTranslateY(108); 
        
        //------Level 8 Button -------- 
        Image level8Icon = new Image("Labels/Level Numbers/Label L8.png", 65, 65, true, false);
        Button level8Button = new Button(); 
    
        makeButton(level8Button, level8Icon, 8, manager, game); 
        //Set position 
        level8Button.setTranslateX(228); 
        level8Button.setTranslateY(108); 
        
         //------Back Button -------- 
        Image backIcon = new Image("Buttons/Back Button.png", 70, 70, false, false);

        Button backButton = new Button(); 
        backButton.setShape(new Circle(200));
        backButton.setMaxSize(70,70);
        backButton.setGraphic(new ImageView(backIcon));
        backButton.setStyle("-fx-background-color: #677367;"); 

        // Apply the effect to the button
        backButton.setEffect(LevelsShadow());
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
       
        // --- Level Failed Label ---- 
        Image levelSelectLabel = new Image("Labels/Level Select.png",  600, 600, true, false);
        ImageView imageViewLevelSelectLabel = new ImageView(levelSelectLabel); 
        //Set position 
        imageViewLevelSelectLabel.setTranslateX(0); 
        imageViewLevelSelectLabel.setTranslateY(0); 
        
        getChildren().addAll(imageViewLevelSelectBackground, backButton, imageViewLevelSelectLabel, level1Button, level2Button, level3Button, level4Button, level5Button, level6Button, level7Button, level8Button);

    } 

    /*
    Summary: Initializes/creates the level buttons 
    Description: Configures the button shape, size, graphic, hover effects, and click action.
                When clicked, the button selects the corresponding level in the game and
                transitions to the game screen.
    Parameters: 
        levelButton : Button
            The button to configure 
        levelIcon : Image
            The image to display on the button 
        levelNum : int
            The level number the button represents 
        manager : ScreenManager
            Manages screen transitions between menu and game  
        game : ParkingGame
            Provides access to level selection and game  
    */

    private void makeButton(Button levelButton, Image levelIcon, int levelNum, ScreenManager manager, ParkingGame game) { 

        //Set style (shape, color) of levels button 
        Rectangle rLevels = new Rectangle(80,80); 
       
        // set rounded corners
        rLevels.setArcHeight(40);
        rLevels.setArcWidth(40); 
        levelButton.setShape(rLevels);
        levelButton.setMaxSize(65,65);
        levelButton.setGraphic(new ImageView(levelIcon));
        levelButton.setStyle("-fx-background-color: #677367;"); 
        // Apply the effect to the button
        levelButton.setEffect(LevelsShadow());
        
        //If cursor is on button, change to darker color 
        levelButton.setOnMouseEntered((MouseEvent e) -> {
            levelButton.setStyle("-fx-background-color: #525a52ff;");
        });
        //If cursor is not on button, change to normal color 
        levelButton.setOnMouseExited((MouseEvent e) -> {
            levelButton.setStyle("-fx-background-color: #677367;");
        }); 
        //If button is pressed, change to game screen according to selected level 
        levelButton.setOnAction(e -> {
            if (levelNum == 1){ 
                game.selectLevel(0); 
            } 
            else if (levelNum == 2){ 
                game.selectLevel(1); 
            } 
            else if (levelNum == 3){ 
                game.selectLevel(2); 
            } 
            else if (levelNum == 4){ 
                game.selectLevel(3); 
            } 
            else if (levelNum == 5){ 
                game.selectLevel(4); 
            } 
            else if (levelNum == 6){ 
                game.selectLevel(5); 
            } 
            else if (levelNum == 7){ 
                game.selectLevel(6); 
            } 
            else if (levelNum == 8){ 
                game.selectLevel(7); 
            } 
            else { 
                game.selectLevel(0); 
            }
            manager.show("game"); 
        }); 

    }

    /*
    Summary: Creates a standardized DropShadow effect for level buttons.
    Description: Creates a Gaussian DropShadow with fixed color, offsets, and blur radius.
                This shadow is applied to all level buttons for consistent visuals. 
    Returns:
        DropShadow : A DropShadow object to be applied to a button.
    */

    private DropShadow LevelsShadow(){ 
        //Shadows for level buttons 
        DropShadow LevelsShadow = new DropShadow();
        // Customize the shadow properties
        LevelsShadow.setColor(Color.web("#56615a"));
        LevelsShadow.setOffsetX(3.0);
        LevelsShadow.setOffsetY(3.0);
        LevelsShadow.setRadius(0);
        LevelsShadow.setBlurType(BlurType.GAUSSIAN);

        return LevelsShadow; 
    }

}

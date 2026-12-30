/*
PROGRAM NAME: InstructionsOverlay.java

SUMMARY: Displays the instructions screen for the Parking Simulator game 

DATE: January 5 2026

DESCRIPTION:
The InstructionsOverlay class displays game instructions to the player. 
It includes a background image and a back button that allows the player to return to the start screen. 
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



public class InstructionsOverlay extends StackPane { 
    /*
    Summary: Constructs the Instructions overlay screen.
    Description: Loads the instructions image, creates a back button with hover effects,
    and registers actions to return to the start screen using the ScreenManager.
    Parameters: 
        manager : ScreenManager
            Controls screen transitions between game menus and overlays 
    */
    
    public InstructionsOverlay(ScreenManager manager) {
        
        setPrefSize(953, 536);
        setVisible(false);    
        setStyle( 
    "-fx-background-color: rgba(0, 0, 0, 0.6);"
        );
        // --- Start Screen Background ---- 
        Image instructionsBackground = new Image("Levels/Instructions Background.png",  953, 536, true, false);
        ImageView imageViewinstructionsBackground = new ImageView(instructionsBackground); 

        DropShadow InstructionsScreenShadow = new DropShadow();
        // Customize the shadow properties
        InstructionsScreenShadow.setColor(Color.web("#4e574fff"));
        InstructionsScreenShadow.setOffsetX(3.0);
        InstructionsScreenShadow.setOffsetY(3.0);
        InstructionsScreenShadow.setRadius(0);
        InstructionsScreenShadow.setBlurType(BlurType.GAUSSIAN);

         //Back Button 
        Image backIcon = new Image("Buttons/Back Button.png", 70, 70, false, false);

        Button backButton = new Button(); 
        backButton.setShape(new Circle(200));
        backButton.setMaxSize(70,70);
        backButton.setGraphic(new ImageView(backIcon));
        backButton.setStyle("-fx-background-color: #677367;"); 

        // Apply the effect to the button
        backButton.setEffect(InstructionsScreenShadow);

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
         
        getChildren().addAll(imageViewinstructionsBackground, backButton);

    } 
}

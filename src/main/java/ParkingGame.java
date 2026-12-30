/*
PROGRAM NAME: ParkingGame.java 

SUMMARY: Parking Simulator 

DATE - Started December 15, 2025, Ended January 19, 2026 

DESCRIPTION - "Pro Parking Challenge" is a fun driving game that tests precision, 
patience, and control. Players must avoid obstacles and park vehicles accurately within designated spaces. 
Each level increases in difficulty, introducing tighter spaces, different obstacles, and new driving challenges. 
"Pro Parking Challenge" implements smooth controls, creative visuals, and a focus on skill-based gameplay. 

VARIABLE LIST: 
    Angle/turn variables  
        int defaultAngle = 0; 
        int currentAngle; 
    
    Collision dectection status of vechicle collision points 
        boolean collisionResult = false; 
        boolean leftTopStatus = false; 
        boolean rightTopStatus = false; 
        boolean leftBottomStatus = false; 
        boolean rightBottomStatus = false; 

    Initial stopwatch status  
        private long startTime = -1;
        private boolean stopwatchRunning = true;
        private Label stopwatchLabel;

    Initialize array of level images 
        Image[] levelImages = new Image[8]; // 8 levels

    Vehicle and level background images 
        private ImageView imageViewVehicle;     
        private ImageView levelBackground;  
    
    Vehicle images 
        int currentVehicle = 0; 
        private final String[] vehicleImages = {
            "Garage/red truck.png",
            "Garage/UrbanGlide.png",
            "Garage/TitanHauler.png", 
            "Garage/SuncrestBreeze.png"
        };

    Initial movement and turn amount for default vehicle 
        int movementSpeed = 2; 
        int turnAmount = 1; 
    
    Sound effects varaibles 
        MediaPlayer completeSound;
        boolean playCompletedSound = true; 
        boolean playFailedSound = true; 


SELF-ASSESSMENT
I believe this program deserves a Level 4+ because it demonstrates advanced problem-solving, strong organization, and effective use of object-oriented programming learned in class. 
I exceeded the Level 3 expectations by creating a complete parking simulator with multiple levels, realistic vehicle movement, and detailed collision detection.

Logical and organized structure:
    The game is divided into clear sections, including vehicle movement, collision detection, level management, stopwatch timing, sound effects, 
    and multiple overlay screens (start, settings, level select, instructions, completed, and failed). The code is well-indented, thoroughly 
    commented, and uses clear and meaningful naming conventions.

Advanced coding concepts:
    I used trigonometry to handle realistic turning and movement as well as pixel color-based collision detection to detect obstacles. 
    I also applied advanced control flow using nested if/else statements, switch cases, arrays, and loops to manage player input, level logic, and game states.

Strategic gameplay mechanics:
    The program continuously checks multiple collision points on the vehicle to prevent illegal movement and ensure accurate parking. 
    Difficulty increases across levels through tighter spaces, diagonal parking, different vehicle sizes, and varied starting angles, 
    while a stopwatch and sound effects provide a pleasent gameplay experience. 

Code organization:
    The program includes complete headers, consistent formatting, and well-structured methods that each serve a clear purpose. 
    The code is easy to follow, well-documented, and demonstrates a high level of polish and attention to detail.
*/

import java.util.HashSet;
import java.util.Set;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import static java.lang.Math.*;
import javafx.scene.image.PixelReader;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.net.URL;


public class ParkingGame extends Application {
    private final Set<KeyCode> activeKeys = new HashSet<>();
    private MediaPlayer backgroundMusic;

    int defaultAngle = 0; 
    int currentAngle; 
    boolean collisionResult = false; 
    boolean leftTopStatus = false; 
    boolean rightTopStatus = false; 
    boolean leftBottomStatus = false; 
    boolean rightBottomStatus = false; 

    private long startTime = -1;
    private boolean stopwatchRunning = true;
    private Label stopwatchLabel;

    Image[] levelImages = new Image[8]; // 8 levels

    int currentLevel = 0;

    private ImageView imageViewVehicle;     
    private ImageView levelBackground;  
    
    int currentVehicle = 0; 
    private final String[] vehicleImages = {
        "Garage/red truck.png",
        "Garage/UrbanGlide.png",
        "Garage/TitanHauler.png", 
        "Garage/SuncrestBreeze.png"
    };

    int movementSpeed = 2; 
    int turnAmount = 1; 
   
    MediaPlayer completeSound;
    boolean playCompletedSound = true; 
    boolean playFailedSound = true; 



    @Override
    /*
    Summary: Initializes and launches the Parking Simulator game.
    Description: Sets up the main game window, loads images, sounds, and fonts 
    initializes levels, vehicles, overlays, keyboard input, and starts the main game loop.
    Parameters:
        stage : Stage
            The primary stage used to display the game scene 
    */
    public void start(Stage stage) { 
        
        //Set and play background music 
        URL backgroundResource = getClass().getResource("/sound/Game Background Music.wav");
        Media backgroundMedia = new Media(backgroundResource.toExternalForm());
        backgroundMusic = new MediaPlayer(backgroundMedia);
        backgroundMusic.setCycleCount(MediaPlayer.INDEFINITE); 
        backgroundMusic.setVolume(0.5); // Note - From 0.0 -1.0 
        backgroundMusic.play();

        //Set level images 
        levelImages[0] = new Image("Levels/Level1.png", 953, 536, true, false);
        levelImages[1] = new Image("Levels/Level2.png", 953, 536, true, false);
        levelImages[2] = new Image("Levels/Level3.png", 953, 536, true, false);
        levelImages[3] = new Image("Levels/Level4.png", 953, 536, true, false);
        levelImages[4] = new Image("Levels/Level5.png", 953, 536, true, false);
        levelImages[5] = new Image("Levels/Level6.png", 953, 536, true, false);
        levelImages[6] = new Image("Levels/Level7.png", 953, 536, true, false);
        levelImages[7] = new Image("Levels/Level8.png", 953, 536, true, false);

        ScreenManager screenManager = new ScreenManager();

        Pane pane = new Pane();
        pane.setPrefSize(953,536);
       
        //Initialize screens 
        StartOverlay startScreen = new StartOverlay(screenManager, this);
        SettingsOverlay settingsScreen = new SettingsOverlay(screenManager, this);
        LevelSelectOverlay levelSelectScreen = new LevelSelectOverlay(screenManager, this);
        LevelFailedOverlay levelFailed = new LevelFailedOverlay(screenManager, this);
        LevelCompletedOverlay levelCompleted = new LevelCompletedOverlay(screenManager, this);
        InstructionsOverlay instructionsScreen = new InstructionsOverlay(screenManager);
        RedlineRangerOverlay redlineRangerScreen = new RedlineRangerOverlay(screenManager, this);
        UrbanGlideOverlay urbanGlideScreen = new UrbanGlideOverlay(screenManager, this);
        TitanHaulerOverlay titanHaulerScreen = new TitanHaulerOverlay(screenManager, this);
        SuncrestBreezeOverlay suncrestBreezeScreen = new SuncrestBreezeOverlay(screenManager, this);

        //Set background image 
        levelBackground = new ImageView(levelImages[currentLevel]);
        pane.getChildren().add(levelBackground);

        //Set vehicle image 
        Image vehicle = new Image(vehicleImages[currentVehicle], 90, 134, true, false);
        imageViewVehicle = new ImageView(vehicle);       
            
        pane.getChildren().add(imageViewVehicle); 

        //Create stopwatch 
        stopwatchLabel = new Label("00:00");
        stopwatchLabel.setTextFill(Color.WHITE);
        // Load custom font
        Font stopwatchFont = Font.loadFont(
            getClass().getResourceAsStream("/fonts/Melon Pop.ttf"),
            25
        );

        // Apply font
        stopwatchLabel.setFont(stopwatchFont);

        pane.getChildren().add(stopwatchLabel);

        //Add screens 
        screenManager.addScreen("game", pane);
        screenManager.addScreen("start", startScreen);
        screenManager.addScreen("settings", settingsScreen);
        screenManager.addScreen("levelSelect", levelSelectScreen);
        screenManager.addScreen("levelFailed", levelFailed);
        screenManager.addScreen("levelCompleted", levelCompleted);
        screenManager.addScreen("instructions", instructionsScreen);
        screenManager.addScreen("redlineRanger", redlineRangerScreen);
        screenManager.addScreen("urbanGlide", urbanGlideScreen);
        screenManager.addScreen("titanHauler", titanHaulerScreen);
        screenManager.addScreen("suncrestBreeze", suncrestBreezeScreen);

        //Show start screen 
        screenManager.show("start");

        //Create the scene and display it.        
        Scene scene = new Scene(screenManager.getRoot(), 953, 536); 

        //Enable a Pane to receive keyboard focus
        pane.setFocusTraversable(true);
        pane.requestFocus();

        // Track key presses
        scene.setOnKeyPressed(event -> activeKeys.add(event.getCode()));
        // Track key releases
        scene.setOnKeyReleased(event -> activeKeys.remove(event.getCode()));

        // --- Debugging circles to see collision hitpoints --- (KEPT FOR DEBUGGING PURPOSES)
        // Circle point1 = new Circle(450, 350, 6.0);
        // point1.setFill(Color.BLUE); // Set the color of the point
        // pane.getChildren().add(point1);


        // Circle point2 = new Circle(540, 350, 6.0);
        // point2.setFill(Color.WHITE); // Set the color of the point
        // pane.getChildren().add(point2);


        // Circle point3 = new Circle(450, 484, 6.0);
        // point3.setFill(Color.YELLOW); // Set the color of the point
        // pane.getChildren().add(point3);


        // Circle point4 = new Circle(540, 484, 6.0);
        // point4.setFill(Color.GREEN); // Set the color of the point
        // pane.getChildren().add(point4);

        loadLevel(0, imageViewVehicle, levelBackground); 

        //Completed sound 
        URL completedSoundResource = getClass().getResource("/Sound/Level Completed Sound.wav");
        Media compeltedMedia = new Media(completedSoundResource.toExternalForm());
        MediaPlayer completedSoundPlayer = new MediaPlayer(compeltedMedia);
        completedSoundPlayer.setVolume(1.0);

        completedSoundPlayer.setOnEndOfMedia(() -> {
        completedSoundPlayer.stop();
        });
        
        //Level failed sound 
        URL failedSoundResource = getClass().getResource("/Sound/Level Failed Sound.wav");
        Media failedMedia = new Media(failedSoundResource.toExternalForm());
        MediaPlayer failedSoundPlayer = new MediaPlayer(failedMedia);
        failedSoundPlayer.setVolume(1.0);

        failedSoundPlayer.setOnEndOfMedia(() -> {
        failedSoundPlayer.stop();
        });

        //Back Button
        Image backIcon = new Image("Buttons/Back Button.png", 40, 40, false, false);
        Button backButton = new Button();
        backButton.setShape(new Circle(200));
        backButton.setMaxSize(40,40);
        backButton.setGraphic(new ImageView(backIcon));
        backButton.setStyle("-fx-background-color: #677367;");

        // Apply the effect to the button
        DropShadow shadow = new DropShadow();
        
        // Customize the shadow properties
        shadow.setColor(Color.web("#4e574fff"));
        shadow.setOffsetX(3.0);
        shadow.setOffsetY(3.0);
        shadow.setRadius(0);
        shadow.setBlurType(BlurType.GAUSSIAN);

        backButton.setEffect(shadow);

        backButton.setTranslateY(465);
        backButton.setTranslateX(880);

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
        screenManager.show("start");
         });
       
        pane.getChildren().add(backButton); 


        // The game loop
        new AnimationTimer() {
            @Override
            
            public void handle(long now) { 
                //--- Add stopwatch ---
                //Set stopwatch positions for each level 
                if (currentLevel == 0){
                    stopwatchLabel.setTranslateX(95);
                    stopwatchLabel.setTranslateY(20);
                }
                if (currentLevel == 1) {
                    stopwatchLabel.setTranslateX(85);
                    stopwatchLabel.setTranslateY(430);
                }
                if (currentLevel == 2) {
                    stopwatchLabel.setTranslateX(140);
                    stopwatchLabel.setTranslateY(485);
                }
                if (currentLevel == 3) {
                    stopwatchLabel.setTranslateX(740);
                    stopwatchLabel.setTranslateY(450);
                }
                if (currentLevel == 4) {
                    stopwatchLabel.setTranslateX(70);
                    stopwatchLabel.setTranslateY(400);
                }
                if (currentLevel == 5) {
                    stopwatchLabel.setTranslateX(165);
                    stopwatchLabel.setTranslateY(25);
                }
                if (currentLevel == 6) {
                    stopwatchLabel.setTranslateX(108);
                    stopwatchLabel.setTranslateY(280);
                }
                if (currentLevel == 7) {
                    stopwatchLabel.setTranslateX(70);
                    stopwatchLabel.setTranslateY(430);
                }
               
                //Set start time when the game starts 
                if (startTime < 0) {
                    startTime = now;
                }

                if (stopwatchRunning == true) { 
                    //Calculated elapsed time (nanoseconds) 
                    long elapsedNanos = now - startTime; 
                    //Convert times into seconds and minutes 
                    long millis = elapsedNanos / 1_000_000;

                    long minutes = millis / 60000;
                    long seconds = (millis % 60000) / 1000;

                    stopwatchLabel.setText(
                        String.format("%02d:%02d", minutes, seconds)
                    );
                }

               if (collisionResult == false){ 
                    //Set win status of each corner, determines if the point is in the parking spot  
                    leftTopStatus = false; 
                    rightTopStatus = false; 
                    leftBottomStatus = false;  
                    rightBottomStatus = false; 

                    //Check collision for each collision point 
                    boolean collisionResultTopLeft = detect(1, imageViewVehicle.getX(), imageViewVehicle.getY(), imageViewVehicle,  currentAngle, levelImages[currentLevel], vehicle); 
                    boolean collisionResultTopRight = detect(2, imageViewVehicle.getX()+ vehicle.getWidth(), imageViewVehicle.getY(), imageViewVehicle,  currentAngle, levelImages[currentLevel], vehicle); 
                    boolean collisionResultBottomLeft = detect(3, imageViewVehicle.getX(), imageViewVehicle.getY()+vehicle.getHeight(), imageViewVehicle,  currentAngle, levelImages[currentLevel], vehicle); 
                    boolean collisionResultBottomRight = detect(4, imageViewVehicle.getX()+ vehicle.getWidth(), imageViewVehicle.getY()+ vehicle.getHeight(), imageViewVehicle,  currentAngle, levelImages[currentLevel], vehicle); 
                    boolean collisionResultTopMid = detect(5, imageViewVehicle.getX()+ vehicle.getWidth() / 2, imageViewVehicle.getY(), imageViewVehicle,  currentAngle, levelImages[currentLevel], vehicle); 
                    boolean collisionResultBottomMid = detect(6, imageViewVehicle.getX()+ vehicle.getWidth() / 2, imageViewVehicle.getY()+ vehicle.getHeight(), imageViewVehicle,  currentAngle, levelImages[currentLevel], vehicle); 
                    boolean collisionResultLeftMid = detect(7, imageViewVehicle.getX(), imageViewVehicle.getY()+ vehicle.getHeight() / 2, imageViewVehicle,  currentAngle, levelImages[currentLevel], vehicle); 
                    boolean collisionResultRightMid = detect(8, imageViewVehicle.getX()+ vehicle.getWidth(), imageViewVehicle.getY()+ vehicle.getHeight() / 2, imageViewVehicle,  currentAngle, levelImages[currentLevel], vehicle); 

                     //If all four corners are in the parking spot 
                    if (leftTopStatus && rightTopStatus && leftBottomStatus && rightBottomStatus){
                        //Stop timer 
                        stopwatchRunning = false;
                        //Play completed sound 
                        if (playCompletedSound == true) {
                            completedSoundPlayer.play();
                        }
                        playCompletedSound = false;
                        //Change to level completed screen 
                        screenManager.show("levelCompleted");

                    }
                
                    //If any collision point is hit, level faield 
                    if  (collisionResultTopLeft == true || collisionResultTopRight ==true || collisionResultBottomLeft ==true || collisionResultBottomRight == true || collisionResultTopMid == true || collisionResultBottomMid == true || collisionResultLeftMid == true || collisionResultRightMid == true){
                        //Play failed sound 
                        if (playFailedSound == true) {
                            failedSoundPlayer.play();
                        }
                        playFailedSound = false;
                        //Show failed screen 
                        screenManager.show("levelFailed");
                        stopwatchRunning = false;
                        collisionResult = true;
                    }

                    //If vehicle has no collision, check key input to move vechicle 
                    else { 
                        //Check key inputs from arrow keys or WASD 

                        //Turn left forward, decrease angle by turnAmount 
                        if ((activeKeys.contains(KeyCode.LEFT) && activeKeys.contains(KeyCode.UP)) || (activeKeys.contains(KeyCode.A) && activeKeys.contains(KeyCode.W))) {
                            currentAngle -= turnAmount; 
                        }
                        //Turn right forward, increase angle by turnAmount 
                        if ((activeKeys.contains(KeyCode.RIGHT) && activeKeys.contains(KeyCode.UP)) || (activeKeys.contains(KeyCode.D) && activeKeys.contains(KeyCode.W))) {                 
                            currentAngle += turnAmount; 
                        }
                        //Turn left backwards, increase angle by turnAmount 
                        if ((activeKeys.contains(KeyCode.LEFT) && activeKeys.contains(KeyCode.DOWN)) || (activeKeys.contains(KeyCode.A) && activeKeys.contains(KeyCode.S))) {
                            currentAngle += turnAmount; 
                        }
                        //Turn right backwards, decrease angle by turnAmount 
                        if ((activeKeys.contains(KeyCode.RIGHT) && activeKeys.contains(KeyCode.DOWN)) || (activeKeys.contains(KeyCode.D) && activeKeys.contains(KeyCode.S))){
                                currentAngle -= turnAmount; 
                        }
                        //Move forward 
                        if ((activeKeys.contains(KeyCode.UP)) || (activeKeys.contains(KeyCode.W))) {
                            //Set x position of frame (left top corner) by calculating position using trigonometry 
                            imageViewVehicle.setX(imageViewVehicle.getX() + movementSpeed * sin(toRadians(currentAngle)));
                            //Set y position of frame (left top corner) by calculating position using trigonometry 
                            imageViewVehicle.setY(imageViewVehicle.getY() - movementSpeed * cos(toRadians(currentAngle)));
                        
                            //Rotate vehicle according to current angle (frame always remains upright)
                            imageViewVehicle.setRotate(currentAngle );   
                        }
                        if (activeKeys.contains(KeyCode.DOWN) || activeKeys.contains(KeyCode.S)) { 
                            //Set x position of frame (left top corner) by calculating position using trigonometry 
                            imageViewVehicle.setX(imageViewVehicle.getX() - movementSpeed * sin(toRadians(currentAngle)));
                            //Set y position of frame (left top corner) by calculating position using trigonometry 
                            imageViewVehicle.setY(imageViewVehicle.getY() + movementSpeed * cos(toRadians(currentAngle)));

                            //Rotate vehicle according to current angle (frame always remains upright)
                            imageViewVehicle.setRotate(currentAngle );
                        } 
                    }
                }
            }
                    
        //Start animation timer      
        }.start();
        
        stage.setScene(scene);
        stage.show();
    }
    /*
    Summary: Starting point of the Parking Simulator 
    Description: Launches the JavaFX application 
    Parameters:
        args : String[]
            Command-line arguments 
    */
    public static void main(String[] args) {
        launch();
    } 

    /*
    Summary: Detects collisions and parking success for a specific vehicle point 
    Description: Uses geometric rotation and pixel-based color detection to determine
    whether a given point on the vehicle is colliding with obstacles, out of bounds,
    or safely inside a parking spot 
    Parameters:
        posValue : int
            Identifies which point of the vehicle is being checked (corners or midpoints)
        xValue, yValue : double
            The coordinates of the collision point
        imageViewTruck : ImageView
            The ImageView representing the vehicle
        angle : int
            The current rotation angle of the vehicle
        levelBackground : Image
            The current level background image
        vehicle : Image
            The vehicle image
    Returns:
        boolean
            true if a collision is detected,
            false if no collision is detected.
    */
    public boolean detect (int posValue, double xValue, double yValue, ImageView imageViewTruck, int angle, Image levelBackground, Image vehicle){ 
       
        //Get x-value of center of the vehicle 
        double xCenter = imageViewTruck.getX() + vehicle.getWidth() / 2;
        //Get y-value of center of the vehicle 
        double yCenter = imageViewTruck.getY() + vehicle.getHeight() / 2;

        //Calculate new X & Y of left-top corner after moving vehicle center to origin 
        double originX = xValue - xCenter; 
        double originY = yValue - yCenter; 

        //Calculate X & Y value after rotating by an angle - Formula only applies when rotating about the origin 
        //x' = x*cos(a) - y*sin(a) 
        //y' = x*sin(a) + y*cos(a)  
        double rotateX = originX * Math.cos(toRadians(angle)) - originY * Math.sin(toRadians(angle)); 
        double rotateY = originX * Math.sin(toRadians(angle)) + originY * Math.cos(toRadians(angle)); 

        //Final X & Y values of the frame's corner after moving vehicle's center from origin to original location 
        int newX = (int) (rotateX + xCenter); 
        int newY = (int) (rotateY + yCenter); 
        
        //Border collision detection - Level failed when vehicle goes out of the screen 
        if (newX <= 0 || newX >= 953 || newY <= 0 || newY >= 536){ 
            return true; 
        }

        else{  
            PixelReader pixelReader = levelBackground.getPixelReader();

            //Calculate X & Y coordinates of the corner of the vehicle from the frame's corner (Accounting for blank image space)
            if (posValue == 1 || posValue == 2){ //Left-top and right-top corner 
                newX = (int) (newX - 10 *sin(toRadians(angle))); 
                newY = (int) (newY - 10 * cos(toRadians(angle))); 
            }
            else if (posValue ==3 || posValue ==4){ //Left-bottom and right-bottom corner 
                newX = (int) (newX + 14 *sin(toRadians(angle))); 
                newY = (int) (newY + 14 * cos(toRadians(angle))); 
            }
            else if (posValue ==5 || posValue ==6) { //Top-middle and bottom-middle 
                newY = (int) (newY - 2); 
            }
            else { //Left-middle and right-middle 
                newX = (int) (newX -2); 
            }

            if (newY < 0) { 
                newY = 0;
            }
            if (newX < 0){ 
                newX = 0; 
            }

            if (newY > 535){ 
                newY = 535; 
            } 

            if (newX > 952){ 
                newX = 952; 
            }

            //Check collision by comparing detected color of the points  
            // If colors detected do match the road or road lines, collision is detected 
            Color colorPoint = pixelReader.getColor(newX, newY);
            
            //Compare color detected with road and line colors (safe-zone colors): 
            //Road color: rgba(103, 115, 103) 
            //Road lines: rgba(255, 255, 255) 
            //Tolerance value due it pixel color variations 

            if ((abs(colorPoint.getRed()*255 - 255) < vehicle.getWidth() && abs(colorPoint.getGreen()*255 - 255) < vehicle.getWidth() && abs(colorPoint.getBlue()*255 - 255) < vehicle.getWidth()) || (abs(colorPoint.getRed()*255 - 103) < 60 && abs(colorPoint.getGreen()*255 - 115) < 60 && abs(colorPoint.getBlue()*255 - 103) < 60)){ 
                //Check if point is in parking spot 
                if (currentLevel == 0 && newX <832 && newX > 672 && newY < 210 && newY > 100 ) {
                    //Set point status 
                    setStatus(posValue); 
                } 
                if (currentLevel == 1 && newX <540 && newX > 340 && newY < 114 && newY > 11 ) {
                    setStatus(posValue); 
                }
                //Parking spot is diagonal - Create safe areas for each corner and compare 
                if (currentLevel == 2) { 
                    if (posValue == 1 && newX <580 && newX > 520 && newY < 308 && newY > 260 ) {
                        setStatus(posValue); 
                    }
                    if (posValue == 2 && newX <520 && newX > 480 && newY < 290 && newY > 235 ) {
                        setStatus(posValue); 
                    } 
                    if (posValue == 3 && newX <660 && newX > 618 && newY < 290 && newY > 187 ) {
                        setStatus(posValue); 
                    } 
                    if (posValue == 4 && newX <620 && newX > 560 && newY < 160 && newY > 120 ) {
                        setStatus(posValue); 
                    }
                } 
                if (currentLevel == 3 && newX <560 && newX > 338 && newY < 114 && newY > 6 ) { 
                    setStatus(posValue); 
                } 
                if (currentLevel == 4 && newX <650 && newX > 454 && newY < 460 && newY > 355 ) { 
                    setStatus(posValue); 
                } 
                if (currentLevel == 5 && newX <370 && newX > 170 && newY < 470 && newY > 360 ) { 
                    setStatus(posValue); 
                } 
                if (currentLevel == 6 && newX <370 && newX > 150 && newY < 180 && newY > 70 ) { 
                    setStatus(posValue); 
                } 
                if (currentLevel == 7) { 
                    if (posValue == 1 && newX <700 && newX > 668 && newY < 145 && newY > 106 ) {
                        setStatus(posValue); 
                    }
                    if (posValue == 2 && newX <750 && newX > 700 && newY < 90 && newY > 45 ) {
                        setStatus(posValue); 
                    } 
                    if (posValue == 3 && newX <840 && newX > 797 && newY < 226 && newY > 190 ) {
                        setStatus(posValue); 
                    } 
                    if (posValue == 4 && newX <871 && newX > 830 && newY < 174 && newY > 140 ) {
                        setStatus(posValue); 
                    }
                }
                
                return false; //No collision deteced 
            } 
            else { 
                return true; //Collision detected 
            } 

        }
       
    }

    /*
    Summary: Sets status of 4 corners - Check if vehicle is successfully parked  
    Description: Marks one of the four vehicle corners as correctly positioned
    inside the parking space.
    Parameters:
        posValue : int
            Identifies which corner of the vehicle is being set.
    */
    private void setStatus(int posValue){
        switch (posValue) {
            case 1:
                leftTopStatus = true;
                break;
            case 2:
                rightTopStatus = true;
                break;
            case 3:
                leftBottomStatus = true;
                break;
            case 4:
                rightBottomStatus = true;
                break;
        }
    }

    /*
    Summary: Set position of vehicles for each level  
    Description: Sets the level background, vehicle starting position, rotation angle,
    resets collision states, stopwatch timing, and sound flags 
    Parameters:
        levelIndex : int
            The index of the level to load 
        imageViewTruck : ImageView
            The ImageView representing the vehicle 
        levelBackground : ImageView
            The ImageView representing the level background 
    */

    public void loadLevel(int levelIndex, ImageView imageViewTruck, ImageView levelBackground) {
        currentLevel = levelIndex;
    
        levelBackground.setImage(levelImages[currentLevel]);
    
        if (currentLevel == 0){
                imageViewTruck.setX(450);
                imageViewTruck.setY(350);
                currentAngle = 0;
                imageViewTruck.setRotate(currentAngle );
            }
            if (currentLevel == 1) {
                imageViewTruck.setX(606);
                imageViewTruck.setY(360);
                currentAngle = 0;
                imageViewTruck.setRotate(currentAngle );
            }
            if (currentLevel == 2) {
                imageViewTruck.setX(700);
                imageViewTruck.setY(335);
                currentAngle = 270;
                imageViewTruck.setRotate(currentAngle );
            }
            if (currentLevel == 3) {
                imageViewTruck.setX(42);
                imageViewTruck.setY(340);
                currentAngle = 90;
                imageViewTruck.setRotate(currentAngle );
            }
            if (currentLevel == 4) {
                imageViewTruck.setX(165);
                imageViewTruck.setY(340);
                currentAngle = 0;
                imageViewTruck.setRotate(currentAngle );
            }
            if (currentLevel == 5) {
                imageViewTruck.setX(780);
                imageViewTruck.setY(110);
                currentAngle = 270;
                imageViewTruck.setRotate(currentAngle );
            }
            if (currentLevel == 6) {
                imageViewTruck.setX(730);
                imageViewTruck.setY(360);
                currentAngle = 45;
                imageViewTruck.setRotate(currentAngle );
            }
            if (currentLevel == 7) {
                imageViewTruck.setX(280);
                imageViewTruck.setY(360);
                currentAngle = 315;
                imageViewTruck.setRotate(currentAngle );
            }
        
            //Reset status of 4 corners 
            leftTopStatus = false;
            rightTopStatus = false;
            leftBottomStatus = false;
            rightBottomStatus = false;

            collisionResult = false;

            // Reset stopwatch
            startTime = -1;
            stopwatchRunning = true;

            playCompletedSound = true;
            playFailedSound = true; 
    }

    /*
    Summary: Selects and loads a new level 
    Description: Calls loadLevel to reset the game state and updates the current level 
    Parameters:
        levelIndex : int
            The index of the selected level 
    Returns:
        int
            The current level index 
    */

    public int selectLevel(int levelIndex) {
        loadLevel(levelIndex, imageViewVehicle, levelBackground);
        currentLevel = levelIndex;
        return currentLevel;
    }

    /*
    Summary: Retrieves the current level number 
    Returns:
        int
            The index of the current level 
    */
    public int getCurrentLevel() {
        return currentLevel;
    }

    /*
    Summary: Set characteristics for each vehicle (speed, turn amount...) 
    Description: Updates the vehicle image, size, movement speed, and turning rate
    based on the selected vehicle type 
    Parameters:
        currentVehicle : int
            The index of the selected vehicle 
    */
    public void selectVehicle(int currentVehicle) {
        int width;
        int height;

    if (currentVehicle == 0){
            width = 90;
            height = 134;
            movementSpeed = 2;
            turnAmount = 1;
        }
        else if (currentVehicle == 1){
            width = 80;
            height = 119;
            movementSpeed = 4;
            turnAmount = 2;
        }
        else if (currentVehicle == 2){
            width = 115;
            height = 155;
            movementSpeed = 1;
            turnAmount = 1;
        }
        else if (currentVehicle == 3){
            width = 70;
            height = 114;
            movementSpeed = 2;
            turnAmount = 2;
        }
        else {
            width = 90;
            height = 134;
        }

        Image vehicle = new Image(vehicleImages[currentVehicle], width, height, true, false);
        imageViewVehicle.setImage(vehicle);
    }

    /*
    Summary: Provides access to the background music  
    Returns: 
        MediaPlayer
            The MediaPlayer controlling background music 
    */ 
    public MediaPlayer getBackgroundMusic() {
        return backgroundMusic; 
    }

} 
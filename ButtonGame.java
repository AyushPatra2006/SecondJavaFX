import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.application.Platform;
import java.util.Random;

public class ButtonGame extends Application {
    private int score = 0;
    private Label scoreLabel;
    private Button exitButton;
    private Random random = new Random();
    @Override
    public void start(final Stage stage) {
	BorderPane root = new BorderPane();
        scoreLabel = new Label("Score: 0");
	root.setTop(scoreLabel);
	exitButton = new Button("Exit");
	root.setBottom(exitButton);
	exitButton.setOnAction(e -> Platform.exit());
	Pane centerPane = new Pane();
	root.setCenter(centerPane);
    	Button[] buttons = new Button[9];
        for (int i = 0; i < 9; i++) {
            Button button;
            if (i == 0) {
                button = new Button("Click me!");
                button.setOnAction(e -> {
                    score++;
                    updateScore();
                    scrambleButtons(random, buttons);
                    exitButton.requestFocus();
                });
            } else {
                button = new Button("Click me?");
                button.setOnAction(e -> {
                    score--;
                    updateScore();
                    scrambleButtons(random, buttons);
                    exitButton.requestFocus();
                });
            }
            buttons[i] = button;
            centerPane.getChildren().add(button);
        }
	scrambleButtons(random, buttons); 
	exitButton.requestFocus();
	Scene scene = new Scene(root, 600, 500);
        stage.setTitle("ButtonGame");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
    private void scrambleButtons(Random random, Button[] buttonArray) {
    	for (Button b : buttonArray) {
    	    double x = random.nextDouble() * 500;
    	    double y = random.nextDouble() * 400;
    	    b.setLayoutX(x);
    	    b.setLayoutY(y);
    	}
    }
    private void updateScore() {
        scoreLabel.setText("Score: " + score);
    }
}

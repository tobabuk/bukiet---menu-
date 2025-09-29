import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Main extends Application {
    private final Random random = new Random();
    int green = random.nextInt(256);

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Menu Program ");
        MenuBar mb = new MenuBar();
        Menu m = new Menu("Pick!");
        MenuItem mi1 = new MenuItem("Option 1");
        MenuItem mi2 = new MenuItem("Option 2");
        MenuItem mi3 = new MenuItem("Option 3");
        MenuItem mi4 = new MenuItem("Option 4");
        m.getItems().addAll(mi1, mi2, mi3, mi4);
        mb.getMenus().add(m);
        TextField tf = new TextField();

        final Text actiontarget = new Text();
        GridPane gridPane = new GridPane();


        mi1.setOnAction(e -> {
            LocalDateTime date = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
            String formattedDateTime = date.format(formatter);
            tf.setText("Current Date" + formattedDateTime);
        });
        mi2.setOnAction(e -> {
            String userInput = tf.getText();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt", true))) {
                writer.write(userInput);
                writer.newLine();
                actiontarget.setText("Text saved to file!");
            } catch (IOException ex) {
                actiontarget.setText("Error saving to file.");
                ex.printStackTrace();
            }
        });
        mi3.setOnAction(e -> gridPane.setStyle("-fx-background-color: rgb(0," + green + ",0);")
        );
        mi4.setOnAction(a -> Platform.exit());
        gridPane.add(mb, 0, 1);
        gridPane.add(actiontarget, 0, 2);
        gridPane.add(tf, 3, 1);
        Scene scene = new Scene(gridPane, 400, 400);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}
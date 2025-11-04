package lk.ijse.inp.inpexam;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Client2 extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(Client2.class.getResource("/client2.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Client 2");
        stage.setScene(scene);
        stage.show();
    }
}

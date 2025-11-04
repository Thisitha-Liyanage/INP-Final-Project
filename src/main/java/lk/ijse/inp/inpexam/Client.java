package lk.ijse.inp.inpexam;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Client extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(Client.class.getResource("/client1.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Client 1");
        stage.setScene(scene);
        stage.show();
    }
}

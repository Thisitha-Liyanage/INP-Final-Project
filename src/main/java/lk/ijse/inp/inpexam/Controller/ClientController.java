package lk.ijse.inp.inpexam.Controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.*;
import java.net.Socket;

public class ClientController {
    public TextField txtUserName;
    @FXML
    private AnchorPane client1Anc;
    @FXML
    private TextArea showMassageFeild;
    @FXML
    private TextField txtMassage;

    private Socket socket;
    private DataInputStream inputStream;
    private DataOutputStream outputStream;
    private String userName;

    @FXML
    void connectBtnOnAction(ActionEvent event) throws IOException {
        socket = new Socket("127.0.0.1", 5000);
        outputStream = new DataOutputStream(socket.getOutputStream());
        inputStream = new DataInputStream(socket.getInputStream());

        if(userName == null || userName.equals("")) {
            Alert alert = new Alert(Alert.AlertType.ERROR , "Enter Username");
            return;
        }

        outputStream.writeUTF( userName + ": connected");
        outputStream.flush();

        new Thread(() -> {
            try {
                String msg;
                while ((msg = inputStream.readUTF()) != null) {
                    String finalMsg = msg;
                    Platform.runLater(() -> showMassageFeild.appendText(finalMsg + "\n"));
                }
            } catch (IOException e) {
                Platform.runLater(() -> showMassageFeild.appendText("Disconnected from server.\n"));
            }
        }).start();
    }

    @FXML
    void SendBtnOnAction(ActionEvent event) throws IOException {
        outputStream.writeUTF(userName + " : " + txtMassage.getText());
        outputStream.flush();
        txtMassage.clear();
    }

    @FXML
    void DisconnectBtnOnAction(ActionEvent event) throws IOException {
        outputStream.writeUTF(userName+ " : disconnected");
        outputStream.flush();
        socket.close();
    }

    public void userNameOnAction(ActionEvent actionEvent) {
        userName = txtUserName.getText();
    }
}

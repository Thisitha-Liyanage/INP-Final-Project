module lk.ijse.inp.inpexam {
    requires javafx.controls;
    requires javafx.fxml;


    opens lk.ijse.inp.inpexam to javafx.fxml;
    opens lk.ijse.inp.inpexam.Controller;
    exports lk.ijse.inp.inpexam;
}
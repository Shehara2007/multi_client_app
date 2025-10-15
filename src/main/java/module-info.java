module lk.ijse.chatapplicationexample {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.jdi;


    opens lk.ijse.chatapplicationexample to javafx.fxml;
    exports lk.ijse.chatapplicationexample;
    exports org.example.demo1;
    opens org.example.demo1 to javafx.fxml;
}
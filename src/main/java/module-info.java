module org.example.csc311_gui_basics {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens org.example.csc311_gui_basics to javafx.fxml;
    exports org.example.csc311_gui_basics;
}
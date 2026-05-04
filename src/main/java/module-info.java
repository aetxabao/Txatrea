module edu.masanz.da.tx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens edu.masanz.da.tx.v6 to javafx.fxml;
    opens edu.masanz.da.tx.v7 to javafx.fxml;

    exports edu.masanz.da.tx.v6;
    exports edu.masanz.da.tx.v7;
}

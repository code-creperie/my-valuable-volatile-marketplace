module org.example.myvaluablevolatilemarketplace {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    exports org.example.myvaluablevolatilemarketplace.view;
    opens org.example.myvaluablevolatilemarketplace.view to javafx.fxml;
    exports org.example.myvaluablevolatilemarketplace.viewmodel;
    opens org.example.myvaluablevolatilemarketplace.viewmodel to javafx.fxml;
    exports org.example.myvaluablevolatilemarketplace.model;
    opens org.example.myvaluablevolatilemarketplace.model to javafx.fxml;
    exports org.example.myvaluablevolatilemarketplace.main;
    opens org.example.myvaluablevolatilemarketplace.main to javafx.fxml;
}
package org.example.myvaluablevolatilemarketplace.main;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.myvaluablevolatilemarketplace.model.Repository;
import org.example.myvaluablevolatilemarketplace.view.ProductListController;
import org.example.myvaluablevolatilemarketplace.viewmodel.ProductViewModel;

public class MVVMApplication extends Application {

    private ProductViewModel viewModel = new ProductViewModel(new Repository());

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("/org/example/myvaluablevolatilemarketplace/view/product-list.fxml"));
        Parent root = loader.load();
        ProductListController viewController = loader.getController();
        viewController.setViewModel(viewModel);

        primaryStage.setTitle("My Valuable Volatile Marketplace");
        primaryStage.setScene(new Scene(root, 600, 400));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

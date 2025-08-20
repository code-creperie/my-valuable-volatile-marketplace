package org.example.myvaluablevolatilemarketplace.view;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import org.example.myvaluablevolatilemarketplace.model.Product;
import org.example.myvaluablevolatilemarketplace.viewmodel.ProductViewModel;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ProductListController {

    @FXML
    private ListView<Product> productList;
    private ProductViewModel viewModel;

    public void setViewModel(ProductViewModel viewModel) {
        this.viewModel = viewModel;
        productList.itemsProperty().bind(viewModel.productsProperty()); // **DATA BINDING!**
    }

    @FXML
    private void handleCreateNewProductWindow() throws Exception {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/myvaluablevolatilemarketplace/view/product-creation.fxml"));
            Parent root = loader.load();
            ProductCreationController productCreationController = loader.getController();
            productCreationController.setViewModel(viewModel); // Pass the same ViewModel
            Stage newStage = new Stage();
            newStage.setTitle("Create New Product");
            newStage.setScene(new Scene(root));
            newStage.showAndWait(); // Show and wait for the new window to be closed
    }
}


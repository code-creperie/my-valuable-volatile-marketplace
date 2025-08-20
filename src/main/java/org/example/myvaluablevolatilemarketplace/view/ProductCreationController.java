package org.example.myvaluablevolatilemarketplace.view;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.example.myvaluablevolatilemarketplace.viewmodel.ProductViewModel;

public class ProductCreationController {

    @FXML
    private TextField nameField;

    @FXML
    private TextArea descriptionArea;

    @FXML
    private TextField priceField;

    private ProductViewModel viewModel;

    public void setViewModel(ProductViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void handleCreate() {
        viewModel.addProduct(nameField.getText(), descriptionArea.getText(), priceField.getText());
        clearFields();
    }

    private void clearFields() {
        nameField.clear();
        descriptionArea.clear();
        priceField.clear();
    }
}
package org.example.myvaluablevolatilemarketplace.viewmodel;

import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import org.example.myvaluablevolatilemarketplace.model.Product;
import org.example.myvaluablevolatilemarketplace.model.Repository;


public class ProductViewModel {

    private Repository db;
    private final ListProperty<Product> products =  new SimpleListProperty<>();

    public ProductViewModel(Repository db) {
        this.db = db;
        loadProducts(); // Load products when ViewModel is created
    }

    public ListProperty<Product> productsProperty() {
        return products;
    }

    public void loadProducts() {
        products.set(FXCollections.observableArrayList(db.getProducts()));
    }

    public void addProduct(String name, String description, String price) {
        double parsedPrice = Double.parseDouble(price);
        Product newProduct = new Product(name, description, parsedPrice);
        db.addProduct(newProduct); // Ideally, a model with a database should have methods to store and record methods automatically
        products.add(newProduct);
    }
}

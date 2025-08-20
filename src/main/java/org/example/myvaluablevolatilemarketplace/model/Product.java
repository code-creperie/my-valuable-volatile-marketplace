package org.example.myvaluablevolatilemarketplace.model;

import java.util.ArrayList;
import java.util.List;

public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private List<Comment> comments;

    public Product(int id, String name, String description, double price, List<Comment> comments) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.comments = comments;
    }

    public Product(String name, String description, double price) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.comments = new ArrayList<>();
    }

    // Getters and Setters
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public List<Comment> getComments() {
        return comments;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name: ").append(this.getName()).append("\n");
        sb.append("Description: ").append(this.getDescription()).append("\n");
        sb.append("Price: $").append(this.getPrice()).append("\n");
        if (!this.getComments().isEmpty()) {
            sb.append("Comments:\n");
            for (Comment comment : this.getComments()) {
                sb.append("  - ").append(comment.getAuthor()).append(": ").append(comment.getText()).append("\n");
            }
        }
        return sb.toString();
    }

}


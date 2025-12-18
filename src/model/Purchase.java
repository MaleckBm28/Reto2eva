package model;

import java.time.LocalDate; 


public class Purchase {

    private int purchaseId; 
    private User user;      
    private Product product;
    private LocalDate purchaseDate; 

    public Purchase(int purchaseId, User user, Product product, LocalDate purchaseDate) {
        this.purchaseId = purchaseId;
        this.user = user;
        this.product = product;
        this.purchaseDate = purchaseDate;
    }

    public Purchase() {
    }

    public int getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(int purchaseId) {
        this.purchaseId = purchaseId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    @Override
    public String toString() {
        return "Purchase{" + "user=" + user.getUsername() + ", product=" + product.getName() + ", date=" + purchaseDate + '}';
    }
}

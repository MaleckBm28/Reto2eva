package model;

public abstract class Product {

    private int productId;
    private String name;
    private double price;
    private GameType gameType;
    private int stock;
    private String imagePath;

    public Product(int productId, String name, double price, GameType gameType, int stock) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.gameType = gameType;
        this.stock = stock;
        this.imagePath = imagePath;
    }

    public Product() {
        super();
        this.imagePath = "/images/default_card.png";
    }

    //Getters y Setters
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public GameType getGameType() {
        return gameType;
    }

    public void setGameType(GameType gameType) {
        this.gameType = gameType;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return "Product{" + "productId=" + productId + ", name=" + name + ", price=" + price + ", gameType=" + gameType + ", stock=" + stock + '}';
    }

}

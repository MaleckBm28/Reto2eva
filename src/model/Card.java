package model;


public class Card extends Product {

    private String rarity;

    public Card(String rarity, int productId, String name, double price, GameType gameType, int stock) {
        super(productId, name, price, gameType, stock);
        this.rarity = rarity;
    }

    public Card() {
        super();
        this.rarity = "";
    }

    public String getRarity() {
        return rarity;
    }

    public void setRarity(String rarity) {
        this.rarity = rarity;
    }

    @Override
    public String toString() {
        return "Card{" + super.toString() + ", rarity=" + rarity + '}';
    }
}

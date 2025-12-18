package model;


public class BoosterPack extends Product {

    private int cardAmount; // cantidadCartas

    public BoosterPack(int cardAmount, int productId, String name, double price, GameType gameType, int stock) {
        super(productId, name, price, gameType, stock);
        this.cardAmount = cardAmount;
    }

    public BoosterPack() {
        super();
        this.cardAmount = 0;
    }

    public int getCardAmount() {
        return cardAmount;
    }

    public void setCardAmount(int cardAmount) {
        this.cardAmount = cardAmount;
    }

    @Override
    public String toString() {
        return "BoosterPack{" + super.toString() + ", cardAmount=" + cardAmount + '}';
    }
}

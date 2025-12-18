package model;


public class BoosterBox extends Product {

    private int packAmount;

    public BoosterBox(int packAmount, int productId, String name, double price, GameType gameType, int stock) {
        super(productId, name, price, gameType, stock);
        this.packAmount = packAmount;
    }

    public BoosterBox(int packAmount) {
        this.packAmount = packAmount;
    }

    
    public BoosterBox() {
        super();
        this.packAmount = 0;
    }



    public int getPackAmount() {
        return packAmount;
    }

    public void setPackAmount(int packAmount) {
        this.packAmount = packAmount;
    }

    @Override
    public String toString() {
        return "BoosterBox{" + super.toString() + ", packAmount=" + packAmount + '}';
    }
}

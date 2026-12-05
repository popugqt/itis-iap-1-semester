public abstract class Ticket {
    private final String title;
    private final int basePrice;

    public Ticket(String title, int basePrice) {
        this.title = title;
        this.basePrice = Math.max(basePrice, 0);
    }

    public final String getTitle() {
        return title;
    }

    public final int getBasePrice() {
        return basePrice;
    }

    public abstract int getPrice();
}
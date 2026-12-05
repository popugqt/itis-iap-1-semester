public class PromoTicket extends Ticket {
    private final int discount;

    public PromoTicket(String title, int basePrice, int discount) {
        super(title, basePrice);
        this.discount = Math.min(Math.max(discount, 0), basePrice);
    }

    public int getDiscount() {
        return discount;
    }

    @Override
    public int getPrice() {
        return super.getBasePrice() - getDiscount();
    }
}
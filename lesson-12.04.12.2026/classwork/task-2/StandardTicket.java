public class StandardTicket extends Ticket implements Refundable {
    private boolean refunded = false;
    private final int REFUND_PERCENT = 80;
   
   public StandardTicket(String title, int basePrice) {
       super(title, basePrice);
   } 

   public boolean isRefunded() {
       return refunded;
   }

   @Override
   public int getPrice() {
       return super.getBasePrice();
   }

   @Override
   public int getRefundAmount() {
       if (isRefunded()) {
           return 0;
       }

       return ((int) (super.getBasePrice() * (REFUND_PERCENT/100.0)));
   }

   @Override
   public int refund() {
       if (isRefunded()) {
           return 0;
       }

       int amount = getRefundAmount();
       refunded = true;
       return amount;
   }
}
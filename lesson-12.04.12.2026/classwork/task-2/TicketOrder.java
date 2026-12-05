public class TicketOrder {
    private Ticket[] tickets;

    public TicketOrder(Ticket[] tickets) {
        this.tickets = new Ticket[tickets.length];

        for (int i = 0; i < tickets.length; i++) {
            this.tickets[i] = tickets[i];
        }
    }

    public int getTotal() {
        int total = 0;

        for (int i = 0; i < tickets.length; i++) {
            total += tickets[i].getPrice();
        }

        return total;
    }

    public int getRefundTotal() {
        int total = 0;

        for (int i = 0; i < tickets.length; i++) {
            if (tickets[i] instanceof Refundable) {
                total += ((Refundable) tickets[i]).getRefundAmount();
            }
        }

        return total;
    }

    public int refundAll() {
        int total = 0;

        for (int i = 0; i < tickets.length; i++) {
            if (tickets[i] instanceof Refundable) {
                total += ((Refundable) tickets[i]).refund();
            }
        }

        return total;
    }
}
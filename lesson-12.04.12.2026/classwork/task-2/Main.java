public class Main {
    public static void print(String title, int value) {
        System.out.println(String.format("%s: %d руб.", title, value));
    }
    
    public static void print(int value) {
        System.out.println(String.format("%d руб.", value));
    }

    public static void main(String[] args) {
        Ticket invitation = new Ticket("Приглашение", 0) {
            @Override
            public int getPrice() {
                return 0;
            }
        };

        Ticket[] tickets = {
            new StandardTicket("Обычный билет", 500),
            new PromoTicket("Акционный билет", 400, 100),
            invitation
        };

        for (int i = 0; i < tickets.length; i++) {
            print(tickets[i].getTitle(), tickets[i].getPrice());
        }

        TicketOrder order = new TicketOrder(tickets);

        print(order.getTotal());
        print(order.getRefundTotal());
        print(order.refundAll());
        print(order.refundAll());
        print(order.getRefundTotal());
        print(order.getTotal());
    }
}

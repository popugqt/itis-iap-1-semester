public class Main {
    public static void main(String[] args) {
        Book[] myBooks = new Book[2];
        
        Book bookOne = new Book("Algemv1", "Alekseev DM", 1);
        Book bookTwo = new Book("Algemv2", "Alekseev DM", 301);

        myBooks[0] = bookOne;
        myBooks[1] = bookTwo;
        
        for (Book item : myBooks) {
            System.out.println(item.getInfo());
            System.out.println(item.isLongBook());
        }
    }
}
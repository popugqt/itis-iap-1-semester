public class Book {
    public String title;
    public String author;
    public int pages;

    Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }
    
    public String getInfo() {
        return String.format("title=%s, author=%s, pages=%s", title, author, pages);
    }

    public boolean isLongBook() {
        boolean flag = false;
        
        if (pages > 300) {
            flag = true;
        }

        return flag;
    }
}
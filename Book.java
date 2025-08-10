public class Book {
    String title;
    int releaseYear;
    String author;
    int pages;

    public Book(int pages, String author, int releaseYear, String title) {
        this.pages = pages;
        this.author = author;
        this.releaseYear = releaseYear;
        this.title = title;
    }
    public boolean isBig() {
        return pages > 500;
    }
    public boolean matches(String word) {
        return author.contains(word) || title.contains(word);
    }
    public int estimatePrice() {
          int price = 3 * pages;
         return Math.max(250, price);
    }

}

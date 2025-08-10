public class Main {
    public static void main(String[] args) {

        Book book = new Book(1300, "Лев Толстой", 1867, "Война и Мир");
        Book book2 = new Book(480, "Николай Гоголь", 1842, "Мёртвые души");


        System.out.println("Книга Большая? " + (book.isBig() ? "Да" : "Нет"));
        System.out.println("Стоймость:" + book.estimatePrice() + " руб.");
        System.out.println("Содержит ли слово Война или Мир? " + (book.matches("Война") || (book.matches("Мир")) ? "Да" : "Нет"));

        System.out.println();

        System.out.println("Книга Большая? " + (book2.isBig() ? "Да" : "Нет"));
        System.out.println("Стоймость:" + book2.estimatePrice() + " руб.");
        System.out.println("Содержит ли слово Мёртвые или Души? " + (book2.matches("Мёртвые") || (book2.matches("Души")) ? "Да" : "Нет"));
    }
}
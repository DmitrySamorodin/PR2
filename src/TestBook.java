public class TestBook {
    public static void main(String[] args) {

        Author tolstoy = new Author("Лев Толстой", "tolstoy@example.com", 'M');

        Book book1 = new Book("Война и мир", tolstoy, 1500.0, 5);
        System.out.println("Книга 1: " + book1);

        book1.setPrice(1200.0);
        book1.setQty(3);
        System.out.println("После изменений: " + book1);

        System.out.println("Название: " + book1.getTitle());
        System.out.println("Автор: " + book1.getAuthor().getName());
        System.out.println("Email автора: " + book1.getAuthor().getEmail());

        Book book2 = new Book("Анна Каренина", tolstoy, 900.0);
        System.out.println("Книга 2: " + book2);
    }
}
public class TestAuthor {
    public static void main(String[] args) {

        Author author1 = new Author("Татьяна Иванова", "tanya@example.com", 'F');


        System.out.println("Автор: " + author1);

        author1.setEmail("new_email@example.com");
        System.out.println("Новый email: " + author1.getEmail());

        System.out.println("Имя: " + author1.getName());
        System.out.println("Пол: " + author1.getGender());

        Author author2 = new Author("Петр Сидоров", "peter@mail.com", 'M');
        System.out.println("Второй автор: " + author2);
    }
}

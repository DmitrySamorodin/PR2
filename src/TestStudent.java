public class TestStudent {
    public static void main(String[] args) {
        Student student1 = new Student("Иван Петров", "A12345");
        System.out.println("Студент 1: " + student1);

        student1.setGrade(4.5);
        System.out.println("После установки оценки: " + student1);

        System.out.println("Имя: " + student1.getName());
        System.out.println("Студенческий ID: " + student1.getStudentId());
        System.out.println("Оценка: " + student1.getGrade());

        Student student2 = new Student("Мария Сидорова", "B67890");
        student2.setGrade(3.8);
        System.out.println("Студент 2: " + student2);

        student2.setGrade(4.2);
        System.out.println("После улучшения оценки: " + student2);

    }
}
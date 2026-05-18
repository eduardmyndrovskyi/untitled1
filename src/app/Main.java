package app;

public class Main {

    public static void main(String[] args) {

        Employee employee = new Employee(
                "Іван Петренко",
                "Менеджер",
                "ivan@gmail.com",
                "+380991234567",
                30
        );

        System.out.println("ПІБ: " + employee.getFullName());
        System.out.println("Посада: " + employee.getPosition());
        System.out.println("Email: " + employee.getEmail());
        System.out.println("Телефон: " + employee.getPhone());
        System.out.println("Вік: " + employee.getAge());

        System.out.println();

        Car car = new Car();
        car.start();
    }
}
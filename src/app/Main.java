package app;

public class Main {

    public static void main(String[] args) {

        Person person1 = new Person("John", 30, "Інженер");
        Person person2 = new Person("Mary", 25, "Вчитель");
        Person person3 = new Person("Bob", 35, "Лікар");

        System.out.println("1.");
        person1.printInfo();
        person2.printInfo();
        person3.printInfo();

        System.out.println();

        Person person4 = new Person("Alice", 28, "Архітектор");

        System.out.println("2.");
        person4.printInfo();

        person4.setProfession("Дизайнер");

        System.out.println("(Після оновлення професії)");
        person4.printInfo();
    }
}
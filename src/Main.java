import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.print("1. ");
        ArrayList<BasketballPlayer> Players = new ArrayList<>();
        BasketballPlayer player1 = new BasketballPlayer("firstName1", "lastName1", 56, 14, 35, 67, 13);
        Players.add(player1);
        BasketballPlayer player2 = new BasketballPlayer("firstName2", "lastName2", 72, 16, 23, 70, 10);
        Players.add(player2);
        BasketballPlayer player3 = new BasketballPlayer("firstName3", "lastName3", 32, 25, 31, 75, 11);
        Players.add(player3);
        BasketballPlayer player4 = new BasketballPlayer("firstName4", "lastName4", 46, 13, 43, 56, 23);
        Players.add(player4);
        BasketballPlayer player5 = new BasketballPlayer("firstName5", "lastName5", 54, 19, 42, 43, 32);
        Players.add(player5);
        BasketballPlayer player6 = new BasketballPlayer("firstName6", "lastName6", 50, 21, 50, 78, 10);
        Players.add(player6);
        BasketballPlayer player7 = new BasketballPlayer("firstName7", "lastName7", 102, 6, 53, 86, 5);
        Players.add(player7);

        Collections.sort(Players);
        System.out.println("Ascending:");
        for (BasketballPlayer p : Players) {
            System.out.println(p);
        }

        Players.sort((p1, p2) -> Double.compare(p2.totalPoints(), p1.totalPoints()));
        System.out.println("Descending:");
        for (BasketballPlayer p : Players) {
            System.out.println(p);
        }

        System.out.print("2. ");
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Anna", "Smith", 2004, new ArrayList<>(Arrays.asList(8, 9, 10))));
        students.add(new Student("Bob", "Anderson", 2006, new ArrayList<>(Arrays.asList(7, 7, 9))));
        students.add(new Student("Charlie", "Brown", 2003, new ArrayList<>(Arrays.asList(10, 10, 9))));

        System.out.println("Unsorted:");
        students.forEach(System.out::println);

        students.sort(Comparator.comparing(s -> s.lastName));
        System.out.println("\nSorted by last name:");
        students.forEach(System.out::println);

        students.sort(Comparator.comparingDouble(Student::getAverage));
        System.out.println("\nSorted by average:");
        students.forEach(System.out::println);

        students.sort(Comparator.comparingInt(s -> s.birthYear));
        System.out.println("\nSorted by birth year:");
        students.forEach(System.out::println);

        System.out.print("3. ");
        ArrayList<Car> cars = new ArrayList<>();

        cars.add(new Car("BMW", "X5", 2018, 120000, new Engine("Diesel", 6, 3.0)));
        cars.add(new Car("Toyota", "Corolla", 2020, 80000, new Engine("Petrol", 4, 1.8)));
        cars.add(new Car("Audi", "A6", 2016, 150000, new Engine("Diesel", 6, 2.5)));

        System.out.println("\nUnsorted cars:");
        cars.forEach(System.out::println);

        cars.sort(Comparator.comparingInt(c -> c.year));
        System.out.println("\nSorted by year:");
        cars.forEach(System.out::println);

        cars.sort(Comparator.comparingInt(c -> c.mileage));
        System.out.println("\nSorted by mileage:");
        cars.forEach(System.out::println);

        cars.sort(Comparator.comparingDouble(c -> c.engine.volume));
        System.out.println("\nSorted by engine volume:");
        cars.forEach(System.out::println);
    }
}
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf("%s earns %.2f tenge%n", p.toString(), p.getPaymentAmount());
        }
    }

    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        Employee e1 = new Employee("Nurseyit", "GOAT", "Kartop", 27000.00);
        Employee e2 = new Employee("Optimus praim", "Blue tractor", "Gitara", 50000.00);

        Student s1 = new Student("underpants calvin claein", "Ronaldo", 2.5);
        Student s2 = new Student("PELE", "Messi", 3.8);
        Student s3 = new Student("Kazbek", "GULLIT", 1.9);

        people.add(s1);
        people.add(e1);
        people.add(s2);





























        people.add(e2);
        people.add(s3);

        Collections.sort(people);

        printData(people);
    }
}

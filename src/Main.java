import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> people = new ArrayList<>();

        people.add(new Employee("John", "Lennon", "Manager", 27045.78));
        people.add(new Employee("George", "Harrison", "Engineer", 50000.00));

        people.add(new Student("Ringo", "Starr", 2.5));
        people.add(new Student("Poul", "McCartney", 3.2));

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.println(
                    p.getPosition() + ": " +
                    p.toString() +
                    " earns " +
                    String.format("%.2f", p.getPaymentAmount()) +
                    " tenge"
            );
        }
    }
}

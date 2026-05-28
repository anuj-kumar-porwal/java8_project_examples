import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test {

    public static void main(String arg[]){

        Employee emp1 = new Employee("anuj", 32, 100.0);
        Employee emp2 = new Employee("deepak", 33, 100.0);
        Employee emp3 = new Employee("papa", 60, 150.0);
        Employee emp4 = new Employee("baba", 85, 200.0);
        Employee emp5 = new Employee("raman", 33, 100.0);

        List<Employee> empList= new ArrayList<>();
        empList.add(emp1);
        empList.add(emp2);
        empList.add(emp3);
        empList.add(emp4);
        empList.add(emp5);


        String str = "RajjaRamMohhanRai sgdis a good man";

        List<Integer> numbers = List.of(1, 2, 3, 4);

        Integer sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        System.out.println(numbers.stream().reduce(0, Integer::sum));

        String name = null;

        Stream.of(name).forEach(System.out::println);

    }

}

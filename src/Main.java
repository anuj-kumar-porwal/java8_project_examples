import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main implements A, B{
    public static void main(String[] args) {

        System.out.println("hello java 8");

        Main m = new Main();
        m.show();

        String str = "Mere bhole baba ki jay mere baba ki jay";

        List<String> strList = List.of("anuj", "ram", "deepak", "payal", "mohini", "papa", "mam", "level");

        List<Integer> numList = List.of(1,3,4,20,5,6,7);

        List<Integer> numList1 = List.of(1,47,4,59,50,46,76);

        List<Integer> numList2 = List.of(11,79,44,24,50,64,77);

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

        List<List<String>> nestedList = Arrays.asList(Arrays.asList("kanpur", "Auraiya"),
                Arrays.asList("Etawah", "noida"));



//        flatMapExample(nestedList);

//        groupEmployeeBySalary(empList);

//        reverseString("Mere bhole baba ki jay mere baba ki jay");

//        reverseWordOfString("Mere bhole baba ki jay mere baba ki jay");

//        convertListToMap(numList);

//        sortCustomObject(empList);

//        findEvenNumberFromList(List.of(1,3,4,2,5,6,7));
//
//        System.out.println(findDuplicateNumbersFromList(List.of(1,3,4,2,5,6,7,5, 8, 34, 3, 9)));
//
//        System.out.println(findoutCharactersCount("anuj kumar porwal"));
//
//        System.out.println(sortStringList(List.of("anuj", "ram", "deepak", "payal", "mohini", "papa")));
//
//        System.out.println(sortReverseStringList(List.of("anuj", "ram", "deepak", "payal", "mohini", "papa")));
//
//        System.out.println(reverseSortingUsingLamda(List.of("anuj", "ram", "deepak", "payal", "mohini", "papa")));
//
//        System.out.println(findMaxNumberList(List.of(1,3,4,2,5,6,7)));

        System.out.println(findFirstNonRepeatedCharacter("aabbcccddghskhdfskdhfksdhfhfskdhfkdhuirhobvasonvoerhfkv"));

//        System.out.println(joinListOfString(List.of("anuj", "ram", "deepak", "payal", "mohini", "papa")));
//
//        findSecondHighestNumber(List.of(1,39,4,24,50,6,7));
//
//        findLongestAndShortestString(List.of("anuj", "ram", "deepak", "payal", "mohini", "papa"));
//
//        findSumOfAllNumbers(List.of(1,39,4,24,50,6,7));
//
//        findFrequencyOfWords(str);
//
//        mergeTwoListAndRemoveDuplicate(numList1, numList2); // Stream.concat(list1.strem(), list2.stream()).distinct().toList();
//
//        findPalindromeString(strList);
//
//        findAverageSalaryOfEmployeeList(empList);

//        findFrequencyOfWords();




    }

    private static void flatMapExample(List<List<String>> nestedList) {

        List<String> flattenCities = nestedList.stream().flatMap(city -> city.stream()).toList();
        System.out.println(flattenCities);

        List<String> flattenCities1 = nestedList.stream().flatMap(Collection::stream).toList();
        System.out.println(flattenCities1);
    }

    private static void groupEmployeeBySalary(List<Employee> empList) {

        Map<Double, List<Employee>> groupedEmployee = empList.stream().collect(Collectors.groupingBy(Employee::getSalary));
        System.out.println(groupedEmployee);

        Map<Double, Long> res = empList.stream()
                .collect(Collectors.groupingBy(Employee::getSalary,Collectors.counting()));

        System.out.println(res);
    }

    private static void reverseString(String str) {
        // Mere bhole baba ki jay mere baba ki jay
        String reverseString = new StringBuilder(str).reverse().toString();
        System.out.println(reverseString);

        String reverseWordsOrder = Arrays.stream(str.split(" ")).reduce((a,b) -> b + " " + a).orElse("");
        System.out.println(reverseWordsOrder);
    }

    private static void reverseWordOfString(String str) {
// Mere bhole baba ki jay mere baba ki jay
        String reverseString = Arrays.stream(str.split(" ")).map(word -> new StringBuilder(word).reverse().toString()).collect(Collectors.joining(" "));
        System.out.println(reverseString);
    }

    private static void findAverageSalaryOfEmployeeList(List<Employee> empList) {

        Double avgSalary = empList.stream().mapToDouble(Employee::getSalary).average().orElse(0);
        System.out.println(avgSalary);
    }


    private static void convertListToMap(List<Integer> numList) {

        Map<Integer, Integer> mapRes = numList.stream().collect(Collectors.toMap(num ->num,
                num -> num*num));
        System.out.println(mapRes);

    }

    private static void sortCustomObject(List<Employee> empList) {

        List<Employee> sortedEmployee1 = empList
                .stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .toList();

        System.out.println("sort based on salary desc order: " + sortedEmployee1);

        List<Employee> sortedEmployee2 = empList
                .stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed()
                        .thenComparing(Employee::getName))
                .toList();

        System.out.println("sort based on salary desc then name asc order: " + sortedEmployee1);
    }

    private static void findPalindromeString(List<String> strList) {

        List<String> palindromeStrings = strList.stream().filter(str -> str.equalsIgnoreCase(new StringBuilder(str).reverse().toString())).toList();
        System.out.println(palindromeStrings);
    }

    private static void mergeTwoListAndRemoveDuplicate(List<Integer> numList1, List<Integer> numList2) {

        List<Integer> mergedList = Stream.concat(numList1.stream(), numList2.stream()).distinct().toList();
        System.out.println(mergedList);
    }

    private static void findFrequencyOfWords(String str) {

        Map<String, Long> frequencyCount= Arrays.stream(str.toLowerCase().split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(frequencyCount);

    }

    private static void findSumOfAllNumbers(List<Integer> numbers) {

        Integer sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        System.out.println(numbers.stream().reduce(0, Integer::sum));
    }

    private static void findLongestAndShortestString(List<String> list) {
        String longest =
                list.stream()
                        .max(Comparator.comparingInt(String::length))
                        .orElse(null);

        String shortest =
                list.stream()
                        .min(Comparator.comparingInt(String::length))
                        .orElse(null);
        System.out.println(longest);
        System.out.println(shortest);
    }


    private static void findSecondHighestNumber(List<Integer> numbers){
        System.out.println(numbers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());
    }

    private static String joinListOfString(List<String> list){
        return list.stream().collect(Collectors.joining("-"));
    }

    private static char findFirstNonRepeatedCharacter(String str) {

        //Map<Character, Long> m = str.toLowerCase().chars().filter(c->c!=' ').mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));

        Map<Character, Long> m = str.chars().mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));

        System.out.println(m);

        return m.entrySet().stream().filter(f -> f.getValue()==1).findFirst().get().getKey();
    }

    private static Integer findMaxNumberList(List<Integer> integers) {

        return integers.stream().max(Integer::compare).get();
    }

    public static List<String> reverseSortingUsingLamda(List<String> list) {

        List<String> newList = new ArrayList<>(list);
        newList.sort((a, b) -> b.compareTo(a));

        return newList;
    }

    public static List<String> sortStringList(List<String> list){

        return list.stream().sorted().toList();

    }

    public static List<String> sortReverseStringList(List<String> list){

        return list.stream().sorted(Comparator.reverseOrder()).toList();

    }

    public static void findEvenNumberFromList(List<Integer> numbers){

        var list = numbers.stream().filter(num -> num % 2 == 0).toList();
        System.out.println(list);
    }

    public static List<Integer> findDuplicateNumbersFromList(List<Integer> numbers){

        Set<Integer> numSet = new HashSet<>();

        return numbers.stream().filter(num -> !numSet.add(num)).toList();

    }

    public static Map<Character, Long> findoutCharactersCount(String str){

        IntStream intStream = str.chars();

        Stream<Character> characterStream = intStream.filter(c -> c != ' ').mapToObj(c -> (char) c);

        Map<Character, Long> characterLongMap = characterStream.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        //return characterLongMap;

        Map<Character, Long> result =
                str.toLowerCase().chars()
                        .filter(c -> c!=' ')
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        ));

        return result;

    }


    @Override
    public void show() {
        A.super.show();
    }
}
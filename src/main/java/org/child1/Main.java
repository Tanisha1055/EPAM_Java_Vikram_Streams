package org.child1;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        Set B
         IntStream intstream=IntStream.of(1,2,3,4,5); // or Arrays.stream(intarr) would return Intstream only
         List<Integer> inls=intstream.boxed()
                 .collect(Collectors.toList());
        System.out.println("Stream of Integer: "+inls);
        String pali="cbaabc";
        int len=pali.length();
        boolean isPalindrome=IntStream.range(0,len/2)
                .allMatch(i->pali.charAt(i)==pali.charAt(len-i-1));
        System.out.println("Is String Palindrome :"+isPalindrome);
        Optional<Integer> div3=IntStream.range(100,200)
                .map(num->num*2)
                .filter(n->n%3==0)
                .boxed()
                .findFirst();
        div3.ifPresent(f3->System.out.println("First divisible number by 3 : "+f3));
        List<String> strings = Arrays.asList("this", "is", "a", "long", "list", "of",
                "strings", "to", "use", "as", "a", "demo");
        Map<Boolean,List<String>> evenlen=strings.stream()
                .collect(Collectors.partitioningBy(str->str.length()%2==0));
        //partioning by expects a predicate, so you need to pass a condition, which
        // returns either true or false
        System.out.println("First part of String of even lengths :"+evenlen.get(true));
        System.out.println("Second part of String of even lengths :"+evenlen.get(false));
        List<String> eveco=evenlen.get(true);
        List<String> oddco=evenlen.get(false);
        long evenco=eveco.stream().count();
        long oddcou=oddco.stream().count();
        System.out.println("No. of even len, strings :"+evenco);
        System.out.println("No. of odd len, strings :"+oddcou);

        List<Employee> employeeList = new ArrayList<Employee>();

        employeeList.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        employeeList.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        employeeList.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        employeeList.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
        employeeList.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        employeeList.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        employeeList.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        employeeList.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        employeeList.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
        employeeList.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
        employeeList.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        employeeList.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
        employeeList.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
        employeeList.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
        employeeList.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        employeeList.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
        employeeList.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));

        Optional<Employee> maxsal=employeeList.stream()
                .max(Comparator.comparing(Employee::getSalary));
        Optional<Employee> minsal=employeeList.stream()
                .min(Comparator.comparing(Employee::getSalary));
        maxsal.ifPresent(mxsal->System.out.println("Highest paid employee: "+mxsal));
        minsal.ifPresent(mnsal->System.out.println("Lowest paid employee: "+mnsal));

        List<String> slist=List.of("Hey","there","how","are","you!");
        ArrayList<String> arrl=slist.stream()
                .collect(Collectors.toCollection(ArrayList::new));
        System.out.println("New ArrayList created: "+arrl);

        List<Person> people = Arrays.asList(
                new Person("Alice", "New York", 30),
                new Person("Bob", "Los Angeles", 25),
                new Person("Charlie", "Chicago", 30)
        );

        List<Person> sortper= people.stream()
                .sorted(Comparator.comparing(Person::getAge)
                        .thenComparing(Person::getName,Comparator.reverseOrder()))
                .collect(Collectors.toUnmodifiableList());
        System.out.println("Person compared with age and name are :"+sortper);

        List<Student> students = Arrays.asList(
                new Student("Alice", 10, 88.5),
                new Student("Bob", 12, 91.0),
                new Student("Charlie", 12, 85.0)
        );
        List<Student> sortstu=students.stream()
                .sorted(Comparator.comparing(Student::getGrade,Comparator.reverseOrder())
                        .thenComparing(Student::getScore))
                .collect(Collectors.toUnmodifiableList());
        System.out.println("Compared students are: "+sortstu);

        List<Order> orders = Arrays.asList(
                new Order(1, LocalDate.now().minusDays(10), 150.0),   // within last month
                new Order(2, LocalDate.now().minusMonths(1), 200.0),  // not within last month
                new Order(3, LocalDate.now().minusDays(20), 90.0)     // within last month, but amount too low
        );
        LocalDate date1month=LocalDate.now().minusMonths(1);
        List<Order> ord=orders.stream()
                .filter(or->or.getDate().isAfter(date1month) && or.getAmount()>100.0)
                .collect(Collectors.toUnmodifiableList());
        System.out.println("List of orders which satisfy the condition :"+ord);
        List<List<String>> sentences=List.of(
                        List.of("The quick brown fox jumps over the lazy dog"),
                        List.of("Java streams are powerful"),
                        List.of("This is a test sentence")
                );
        List<String> sentence=sentences.stream()
                .flatMap(sen->sen.stream())
                .flatMap(s->Arrays.stream(s.split(" ")))
                .collect(Collectors.toList());
        System.out.println("Every word is :"+sentence);

//        // Flatten all orders and remove duplicates
//        List<Order> uniqueOrders = customers.stream()
//                .flatMap(customer -> customer.getOrders().stream())
//                .distinct()
//                .collect(Collectors.toList());

        List<Optional<String>> fruits=List.of(
                Optional.of("Apple"),
                Optional.empty(),
                Optional.of("Banana"),
                Optional.empty(),
                Optional.of("Orange"),
                Optional.empty()
        );
        List<String> pfruits=fruits.stream()
                .filter(fr->fr.isPresent())
                .map(Optional::get)
                .collect(Collectors.toList());
        System.out.println("String with present values, other than optional empties are :"+pfruits);

//        Set A

        String Input = "find the top three frequently occurring characters";
        Map<Character,Long> frq=Input.chars()
                .mapToObj(c->(char) c)
                .filter(ch->ch!=' ')
                .collect(Collectors.groupingBy(charac->charac,Collectors.counting()));
        List<Character> freqc=frq.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .map(element->element.getKey())
                .collect(Collectors.toUnmodifiableList());
        int i,n=freqc.size();
        for(i=0;i<3;i++)
        {
            System.out.println("Top 3 freq character :"+freqc.get(i));
        }






    }
}
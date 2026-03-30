import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

@FunctionalInterface
interface StringCombiner<S, S1, S2> {
    abstract S2 combine(S a, S1 b);
}

@FunctionalInterface
interface ConsumerProvider<S> {
    abstract void print(S employee);
}

@FunctionalInterface
interface PredicateProvider<S, T, U, R> {
    abstract R test(S word, T employee, U length);
}

public class LambdaExcercise {

    public static void main(String[] args) {
        /**
         * Custom functional Interface
         */
        StringCombiner<String, String, String> combineString = (s1, s2) -> s1 + " " + s2;

        ConsumerProvider<String> myprovider = (employee) -> System.out.println("Employee : " + employee.toUpperCase());
        PredicateProvider<String, String, Integer, Boolean> mypredicate =
                (word, employee, length) -> employee.startsWith(word) || employee.length() > length;

        /**
         *  Predicate (Define predicate to filter products starting with 'S' or
         * length>5)
         * Predicate take a input and return boolean data
         */
        List<String> products = Arrays.asList("Landline", "TV", "Headphone", "Smartphone");

        /**
         *  Convert Usd dollar to eur by using functional interface
         */

        Function<Double, Double> usdToEur = usd -> usd * 0.93;
        /**
         * Consumer receives data and print or modify .can use .accept or .forEach
         */

        List<String> employees = new ArrayList<>();
        Consumer<String> employeePrint = myprovider::print;
        /**
         * Supplier it takes no arg and return value
         */
        Supplier<Integer> discountSupplier = () -> (int) (Math.random() * 10) + 5;
        Scanner sc = new Scanner(System.in);
        boolean isRun = true;
        while (isRun) {
            System.out.println("Enter your choice:\n1.filter employee\n2.convert usd to dollar\n3.print employees\n4.discount\n5.Combine string\n6.exit");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: {
                    System.out.println("Enter employees count:");

                    int noOfEmployees = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < noOfEmployees; i++) {
                        System.out.println("Enter employee " + (i + 1) + " name");
                        employees.add(sc.nextLine());
                    }
                    System.out.println("Enter the word the employee name starts with:");
                    String word = sc.nextLine();
                    System.out.println("Enter the length the employee name :");
                    int length = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Employees starting with" + word + " or" +
                            "length" + length);

                    Predicate<String> productFilter = (employee) -> mypredicate.test(word, employee, length);


                    for (String employee : employees) {
                        if (productFilter.test(employee)) {
                            System.out.println(employee);
                        }
                    }
                    break;
                }
                case 2: {
                    System.out.println("Enter usd:");
                    double usd = sc.nextDouble();
                    double dollar = usdToEur.apply(usd);
                    System.out.println(usd + "in dollars = " + dollar);
                    break;
                }
                case 3: {
                    System.out.println("-------Employees-------");

                    employees.forEach(employeePrint);
                    break;
                }
                case 4: {

                    System.out.println("Discount:" + discountSupplier.get());
                    break;
                }
                case 5: {
                    System.out.println("Enter string 1");
                    String s1 = sc.nextLine();
                    System.out.println("Enter string 2");
                    String s2 = sc.nextLine();
                    System.out.println(combineString.combine(s1, s2));
                    System.out.println("---------thank you--------");
                    isRun = false;
                    break;
                }
                case 6: {
                    System.out.println("---------thank you--------");
                    isRun = false;
                    break;
                }
            }

        }
    }
}


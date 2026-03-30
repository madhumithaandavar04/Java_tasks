import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

@FunctionalInterface
interface StringCombiner {
    abstract String combine(String a, String b);
}

@FunctionalInterface
interface getConsumer{
    abstract String print(String employee);
}

public class LambdaExcercises {

    public static void main(String[] args) {

          /**
         * Custom functional Interface
         */
        StringCombiner combineString = (s1, s2) -> s1 + " " + s2;
        System.out.println(combineString.combine("Madhu", "mitha"));

        getConsumer consumer=(employee)->"Employee : "+employee.toUpperCase();

        
        /**
         * Task 1 : Predicate (Define predicate to filter products starting with 'S' or
         * length>5)
         * Predicate take a input and return boolean data
         */
        List<String> products = Arrays.asList("Landline", "TV", "Headphone", "Smartphone");

        Predicate<String> productFilter = product -> product.startsWith("S") || product.length() > 5;
        // filter = customLambda("S", 10);
        System.out.println("Filtered products");
        for (String product : products) {
            if (productFilter.test(product)) {
                System.out.println(product);
            }
        }

        /**
         * Task 2: Convert Usd dollar to eur by using functional interface
         * 
         */

        Function<Double, Double> usdToEur = usd -> usd * 0.93;
        List<Double> prices = Arrays.asList(9.99, 25.50, 100.0, 4.99);
        for (Double price : prices) {
            System.out.printf("%.2f",
                    usdToEur.apply(price));

        }

        /**
         * Consumer receives data and print or modify .can use .accept or .forEach
         */
        List<String> employees = Arrays.asList("madhu", "mitha", "abi", "bharathi");
        Consumer<String> employeePrint = employee ->consumer.print(employee);

        for (String emp : employees) {
            employeePrint.accept(emp);

        }
        System.out.println("Employees print using forEach");
        employees.forEach(employeePrint);

        /**
         * Supplier it takes no arg and return value
         * 
         */

        Supplier<Double> discountSupplier = () -> Math.random() * 10 + 5;
        System.out.printf("Discount: %.2f%%", discountSupplier.get());

      

    }

}

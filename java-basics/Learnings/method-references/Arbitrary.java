import java.util.List;
public class Arbitrary{

    public static void main(){
      
    List<String> names=List.of("madhu","mitha");
    names.stream().map(String::toUpperCase).forEach(System.out::println);
}
}

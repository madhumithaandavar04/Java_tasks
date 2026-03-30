
import java.util.List;
public class Static{
public static void print(String name){
    System.out.println(name);
}

public static void main(){
    List<String> names=List.of("madhu","mitha");
    names.forEach(Static::print);
}
}

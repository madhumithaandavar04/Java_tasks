import java.util.List;
public class NonStatic{
public  void print(String name){
    System.out.println(name);
}

    public static void main(){
        NonStatic nonstat=new NonStatic();
    List<String> names=List.of("madhu","mitha");
    names.forEach(nonstat::print);
}
}

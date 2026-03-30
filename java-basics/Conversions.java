import java.util.Scanner;
public class Conversions {
    public static void main(){
        /**
         * Numeric casting
         */
        // int a=100+'a';
        // System.out.print(a);

        /**
         * Boolean casting
         */
        // int b=90;
        // boolean c=b;
        // System.out.print(c);

        Scanner sc=new Scanner(System.in);
        String word=sc.nextLine();
        System.out.println(word);
        int a=sc.nextInt();
        long b=sc.nextLong();
        boolean c=sc.nextBoolean();


        //explicit upcasting

        College clg=new Bit();
        clg.takeclass();
     
        //explicit downcasting
        Bit bit=(Bit)clg;
        bit.hackathon();


        Object obj=567;
      Integer num=null;
        if(obj instanceof Integer){
         num= (Integer)obj;
        }
        System.out.println(num);
       

        
        
    }

}

class College{
    int classes;
    String name;
     void takeclass(){
        System.out.println("taking class from school");
    }
    void prayer(){
        System.out.println("common prayer");

    }

}
class Bit extends College{
    @Override
    void takeclass(){
        System.out.println("Taking class from Bit");

    }
    void hackathon(){
        System.out.println("Bit Hackathon 2026");
    }

    

}



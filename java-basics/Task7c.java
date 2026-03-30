public class Task7c {
   
    /**
     * 
     * @param args
     */
     public static void main(String[] args){
        

 Myclass obj=new Myclass();
    }
}

class Myclass{
    int amount;
     Myclass(int a){
      this.amount=a;
     }
}

/*-----error: constructor Myclass in class Myclass cannot be applied to given types;
 Myclass obj=new Myclass();
             ^
  required: int
  found:    no arguments
  reason: actual and formal argument lists differ in length
1 error------- */
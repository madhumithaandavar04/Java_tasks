public class Task2 {
    /** 
     * @author madhumitha
     * @param args
     */
    public static void main(String[] args){
      /*---initialization--- */  
      byte b1=127;
      byte b2=032;
      
      short s1=32767;
      short s2=0777;
      
      int i1=2_323;
     

      long l1=323213871L;
      long l2=0b0101;

      float f1=3.14f;
      float f2=3.0e8f;

      double d1=3.1415523123;
      
      double d3=100d;

      char c1='A';
      char c2=65;
      
      boolean bool1=true;
      boolean bool2=false;


   
      /*----implicit casting------ */
      byte b=32;
      
    //   char ch=b;
     
      short s=b;
      int i=s;
      long l=i;
      float f=l;
      double d=f;

      
    /*-----explicit casting----- */
      int a1=(int) 343.4637;
      short a2=(short) 234128374;
      float a3=(float) 3232.234782346;
      char ch=(char) 97;
      double a4=(double) 322423.23874f;



    }
}

protected class base {
/**
 * 
 * @return String
 */
    String Method() {

        return "Wow";

    }

}

class Task8 {
    /**
     * @return void
     */

    public void useD() {

        base z = new base();

        System.out.println("base says, " + z.Method());

    }

}

/*----madhumithaa@LTIN-APLLJN3017JYD day1 % javac Task8.java
Task8.java:1: error: modifier protected not allowed here
protected class base {
          ^
1 error------- */
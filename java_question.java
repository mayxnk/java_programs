class Outer {
 
    // Class 2
    // Simple nested inner class
    class Inner {
 
        // show() method of inner class
        public void show()
        {
 
            // Print statement
            System.out.println("In a nested class method");
        }
    }
}
 

public class java_question {
    public static void main(String[] args) {
        double[][] x=new double[4][5];
        System.out.println(x.length+" "+x[2].length);

        // float x;
        // int y = 3, a = 5;
        // x = a + y / 2;
        // System.out.println("x=" + x);

        // int x = (int) 128.75;
        // byte a = (byte) x;
        // System.out.println(a);
        
        Outer.Inner outerObject = new Outer().new Inner();
    }


}

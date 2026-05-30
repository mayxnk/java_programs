abstract class Parent
{
    public Parent()
    {
        System.out.println("Main Base2 kaa constructor hoon");
    }
    public void sayHello()
    {
        System.out.println("Hello");
    }
    abstract public void greet();
}
class Child extends Parent
{
    @Override public void greet()
    {
        System.out.println("Good Morning");
    }
}
abstract class Child2 extends Parent
{
    public void th()
    {
        System.out.println("I am good");
    }
}
public class abstractClasses 
{
    public static void main(String[] args) 
    {
        Child ch = new Child();
        // Parent p = new Parent();
        // Child2 ch1 = new Child2(); - > error
    }
    
}

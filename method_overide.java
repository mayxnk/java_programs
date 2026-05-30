class A
{
    public int a;
    public int meth1()
    {
        return 4;
    }
    public void meth2()
    {
        System.out.println("I am a method 2 of class A");
    }
}
class B extends A
{
    @Override //->should have same return type,same access modifier and same method name for overriding
    public void meth2() 
    {
        System.out.println("I am a method 2 of class B");
    }
    public void meth3()
    {
        System.out.println("I am method 3 of class B");
    }
}

public class method_overide 
{
    public static void main(String[] args) 
    {
        A a  = new A();
        a.meth2();

        B b = new B();
        b.meth2();
    }
}

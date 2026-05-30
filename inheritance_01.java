class Base{
    int x;

    Base()
    {
        System.out.println("I am in base class constructor");
    }
    Base(int x)
    {
        System.out.println("I am in overloaded constructor with value x = "+x);
    }
    public int getX()
    {
        return x;
    }
    public void setX(int x)
    {
        System.out.println("I am in Base setting x now");
        this.x = x;
    }
    public void printMe()
    {
        System.out.println("I am a constructor");
    }
}
class Derived extends Base
{
    int y;
    Derived()
    {
        //super(5);
        System.out.println("I am in derived class constructor");
    }
    Derived(int x,int y)
    {
        super(x);
        System.out.println("I am in overloaded derived constructor with value x = "+x+" and y = "+y);
    }
    public int getY()
    {
        return y;
    }
    public void setY(int y)
    {
        System.out.println("I am in Derived setting y now");
        this.y = y;
    }
}
class ChildOfDerived extends Derived{
    ChildOfDerived()
    {
        System.out.println("I am a child of derived constructor");
    }
    ChildOfDerived(int x,int y,int z)
    {
        super(x,y);
        System.out.println("I am a overloaded constructor of derived with value of z as : "+ z);
    }
}
public class inheritance_01 {
    public static void main(String[] args) 
    {
        //Creating an object of Base Class
        // Base b = new Base();
        // b.setX(10);
        // System.out.println("x = "+b.getX());

        //Creating an object of Derived Class
        //Derived d = new Derived();
        Derived d = new Derived(13,18);
        d.setX(20);
        d.setY(30);
        System.out.println("x = "+d.getX()+"\ny = "+d.getY());

        //Constructor of base class is executed first 
        //ChildOfDerived c1 = new ChildOfDerived();
        ChildOfDerived c1 = new ChildOfDerived(10,11,12);

    }
}

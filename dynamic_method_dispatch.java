//Dynamic method dispatch in JAVA
class Phone
{
    public void greet()
    {
        System.out.println("Good Morning");
    }
    public void name()
    {
        System.out.println("My name is Java in class Phone");
    }
}
class SmartPhone extends Phone
{
    public void swagat()
    {
        System.out.println("Aapka swagat hai");
    }
    public void name()
    {
        System.out.println("My name is Java in class SmartPhone");
    }
}
public class dynamic_method_dispatch 
{
    public static void main(String[] args) 
    {
        // Phone obj = new Phone();
        // obj.name();
        // SmartPhone smobj = new SmartPhone(); -> Allowed

        Phone obj = new SmartPhone(); //Yes it is allowed
       // SmartPhone obj1 = new Phone(); -> //Not Allowed
        obj.name(); //-> method in SmartPhone will run,that is method of object is executed
        obj.greet();
        obj.swagat(); //- > Not allowed
    }
    
}

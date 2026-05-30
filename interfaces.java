interface Bicycle
{
    int a = 45; //-> final
    void applyBrake(int decrement);
    void speedUp(int increment);
}
interface HornBicycle {
    void blowhornk3g();
    void blowhornmhn();
}

class AvonCycle implements Bicycle,HornBicycle
{
    
    void blowHorn()
    {
        System.out.println("Pee poo pee poo");
    }
    public void applyBrake(int decrement)//->important to make public 
    {
        System.out.println("Applying Brake");
    }
    public void speedUp(int increment)
    {
        System.out.println("Applying speedUp");
    }
    public void blowhornk3g()
    {
        System.out.println("Kabhi Khushi Kabhi Gum pee pee pee pee");
    }
    public void blowhornmhn()
    {
        System.out.println("Main hoon naa po po po po");
    }
}

public class interfaces 
{
    public static void main(String[] args) 
    {
        AvonCycle cycle = new AvonCycle();
        cycle.applyBrake(10);
        //You can create properties in Interfaces
        System.out.println(cycle.a);
        //You cannot modify the properties in Interfaces as they are final
        //cycle.a = 30; ->error : properties are final in interfaces

        cycle.blowhornk3g();
        cycle.blowhornmhn();
    }
    
}

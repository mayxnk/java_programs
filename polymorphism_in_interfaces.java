interface Camera
{
    void takeSnap();
    void recordVideo();
    //Default method
    private void greet()
    {
        System.out.println("Good Morning");
    }
    default void record4Kvideo()
    {
        greet();
        System.out.println("Recording 4K video");
    }
}
interface Wifi
{
    String[] getNetworks();
    void connectToNetwork(String network);
}
class MyCellPhone
{
    void callNumber(int phno)
    {
        System.out.println("Calling "+phno);
    }
    void pickCall(int phno)
    {
        System.out.println("Connecting... "+phno);
    }
}
class MySmartPhone extends MyCellPhone implements Wifi,Camera
{
    public void takeSnap()
    {
        System.out.println("Taking Snap");
    }
    public void recordVideo()
    {
        System.out.println("Recording Video");
    }
    public void record4Kvideo() //overridden methods
    {
        System.out.println("Taking Snap and recording 4K video");
    }
    public String[] getNetworks()
    {
        System.out.println("Getting List of networks");
        String[] networkList = {"Harry","Prashanth","Bootcamp"};
        return networkList;
    }
    public void connectToNetwork(String network)
    {
        System.out.println("Connecting to "+network);
    }
}


public class polymorphism_in_interfaces 
{
    public static void main(String[] args) 
    {
        Camera cam1 = new MySmartPhone(); //this is a smartphone but use it as a camera
        //cam1.getNetworks(); - > error
        cam1.takeSnap();
        cam1.record4Kvideo();
        

        MySmartPhone s1 = new MySmartPhone();
        s1.takeSnap();
        s1.record4Kvideo();
        s1.getNetworks();
        s1.callNumber(672682);

    }    
}

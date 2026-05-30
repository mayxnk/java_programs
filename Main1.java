class Vehicle{
    int wheelsCount;
    Vehicle(){
        System.out.println("Inside Parent constructor");
    }
    Vehicle(int w){
        this.wheelsCount = w;
        System.out.println("Inside Parent constructor with input "+w);

    }
    void start(){
        System.out.println("Vehicle Started");
    }
}
class Car extends Vehicle{
    Car(){
        super(4);
        System.out.println("Inside Child constructor");
    }
    void start(){//Method Overriding
        super.start();
        System.out.println("Car Started");
    }
}
class Main1 {
    public static void main(String[] args) {
        // Rectangle r1 = new Rectangle(4,7);
        // System.out.println(r1.calcArea());
        Car c1 = new Car();
        c1.wheelsCount = 4;
        c1.start();
    }
}
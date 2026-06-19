package Class_11;
class Car{
    String model;
    int price;
    Car(){
        model="Toyota";
        price=155000;
    }
    Car(String model, int price) {
        this.model = model;
        this.price = price;
    }
    public void ShowDetails(){
        System.out.println("Model: "+model);
        System.out.println("Price: "+price);
    }

}

public class Program_5 {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.ShowDetails();
        Car car2 = new Car("Toyota", 10000);
        car2.ShowDetails();
    }
}

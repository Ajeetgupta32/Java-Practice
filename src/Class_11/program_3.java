package Class_11;
class Rectangle{
    double length;
    double width;

    Rectangle(){
        length = 0;
        width = 0;

    }
    Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }
    public void Multiply(){
        System.out.println("Multiplication is:"+length*width);

    }

}

public class program_3 {
    public static void main(String[] args) {
        Rectangle rectangle1 = new Rectangle(5, 10);
        rectangle1.Multiply();
        Rectangle rectangle2 = new Rectangle(30,35);
        rectangle2.Multiply();
    }

}

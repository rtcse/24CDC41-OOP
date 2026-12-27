import java.util.Scanner;

class Circle
{
    private double radius;

    public void getData()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius of the circle: ");
        radius = sc.nextDouble();
    }

    public double area()
    {
        return Math.PI * radius * radius;
    }

    public void calAreaAndShow()
    {
        System.out.printf("Area of the circle = %.2f%n", area());
    }
}

public class CircleArea
{
    public static void main(String[] args)
    {
        Circle c = new Circle();

        c.getData();
        c.calAreaAndShow();
    }
}

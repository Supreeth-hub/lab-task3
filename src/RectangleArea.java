import java.util.Scanner;

public class RectangleArea {

    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle();


        rectangle.getData();
        rectangle.computeField();
        rectangle.fieldDisplay();
    }
}


class Rectangle {
    private double length;
    private double width;
    private double area;


    public void getData() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the length of the rectangle: ");
        length = scanner.nextDouble();

        System.out.print("Enter the width of the rectangle: ");
        width = scanner.nextDouble();
    }


    public void computeField() {
        area = length * width;
    }

    public void fieldDisplay() {
        System.out.println("\n--- Rectangle Details ---");
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + area);
    }
}

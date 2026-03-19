public class object{
    public static void main(String[] args) {


        Car myCar = new Car("Mustang", "Ford", 2023, 55000.00, "Red", 10);


        System.out.println("Initial State:");
        System.out.println(myCar);

        myCar.sell();
        System.out.println("\n--- One car has been sold! ---");

        System.out.println("\nChecking fields manually:");
        System.out.println("Brand: " + myCar.getBrand());
        System.out.println("Model: " + myCar.getModel());
        System.out.println("Year: " + myCar.getYear());
        System.out.println("Price: $" + myCar.getPrice());
        System.out.println("Color: " + myCar.getColor());
        System.out.println("Quantity: " + myCar.getQuantity());


        myCar.setColor("Blue");
        myCar.setPrice(52000.00);
        myCar.delivery(5); // Add 5 cars


        System.out.println("\nFinal State (after updates):");
        System.out.println(myCar);
    }
}


class Car {


    private String model;
    private String brand;
    private int year;
    private double price;
    private String color;
    private int quantity;


    public Car(String model, String brand, int year, double price, String color, int quantity) {
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.price = price;
        this.color = color;
        this.quantity = quantity;
    }


    public String getModel() { return model; }
    public String getBrand() { return brand; }
    public int getYear() { return year; }
    public double getPrice() { return price; }
    public String getColor() { return color; }
    public int getQuantity() { return quantity; }


    public void setModel(String model) { this.model = model; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setYear(int year) { this.year = year; }
    public void setPrice(double price) { this.price = price; }
    public void setColor(String color) { this.color = color; }
    public void setQuantity(int quantity) { this.quantity = quantity; }


    public void delivery(int amount) {
        this.quantity += amount;
    }


    public void sell() {
        if (this.quantity > 0) {
            this.quantity--;
        } else {
            System.out.println("Error: No cars left to sell!");
        }
    }


    @Override
    public String toString() {
        return "Car [" +
                "Brand='" + brand + '\'' +
                ", Model='" + model + '\'' +
                ", Year=" + year +
                ", Price=$" + price +
                ", Color='" + color + '\'' +
                ", Quantity=" + quantity +
                ']';
    }
}
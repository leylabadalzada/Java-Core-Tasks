public class Truck extends Vehicle{
    public String loadCapacity;
    public String axleCount;

    public Truck(String loadCapacity, String axleCount, String brand, String model, String year, String city, String mileage, Integer price) {
        super(brand, model, year, city, mileage, price);
        this.loadCapacity = loadCapacity;
        this.axleCount = axleCount;
    }


    public String showInfo() {
        return "Truck{" +
                "loadCapacity='" + loadCapacity + '\'' +
                ", axleCount='" + axleCount + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year='" + year + '\'' +
                ", city='" + city + '\'' +
                ", mileage='" + mileage + '\'' +
                ", price=" + price +
                '}';
    }
}

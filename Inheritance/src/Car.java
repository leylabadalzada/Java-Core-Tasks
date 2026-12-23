public class Car extends Vehicle{
    public String doorCount;
    public String fuelType;
    public String transmission;

    public Car(String doorCount, String fuelType, String transmission, String brand, String model, String year, String city, String mileage, Integer price) {
        super(brand, model, year, city, mileage, price);
        this.doorCount = doorCount;
        this.fuelType = fuelType;
        this.transmission = transmission;
    }


    public String showInfo() {
        return "Car{" +
                "doorCount='" + doorCount + '\'' +
                ", fuelType='" + fuelType + '\'' +
                ", transmission='" + transmission + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year='" + year + '\'' +
                ", city='" + city + '\'' +
                ", mileage='" + mileage + '\'' +
                ", price=" + price +
                '}';
    }
}

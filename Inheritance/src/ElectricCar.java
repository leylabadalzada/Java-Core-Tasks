public class ElectricCar extends Car{
    public String batteryCapacity;
    public String range;

    public ElectricCar(String doorCount, String fuelType, String transmission, String brand, String model, String year, String city, String mileage, Integer price, String batteryCapacity, String range) {
        super(doorCount, fuelType, transmission, brand, model, year, city, mileage, price);
        this.batteryCapacity = batteryCapacity;
        this.range = range;
    }


    public void print(Integer... nums){
        for(Integer i : nums){
            System.out.println(i);
        }
    }
    public String showInfo() {
        return "ElectricCar{" +
                "batteryCapacity='" + batteryCapacity + '\'' +
                ", range='" + range + '\'' +
                ", doorCount='" + doorCount + '\'' +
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

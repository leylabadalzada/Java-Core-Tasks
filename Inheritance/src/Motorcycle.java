public class Motorcycle extends Vehicle{
    public String engineVolume;
    public Boolean hasBox;

    public Motorcycle(String engineVolume, Boolean hasBox, String brand, String model, String year, String city, String mileage, Integer price) {
        super(brand, model, year, city, mileage, price);
        this.engineVolume = engineVolume;
        this.hasBox = hasBox;
    }

   public String showInfo() {
        return "Motorcycle{" +
                "mileage='" + mileage + '\'' +
                ", engineVolume='" + engineVolume + '\'' +
                ", hasBox=" + hasBox +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year='" + year + '\'' +
                ", city='" + city + '\'' +
                ", price=" + price +
                '}';
    }
}

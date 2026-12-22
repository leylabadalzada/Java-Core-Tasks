public class Announcement {
    public  String name;
    public Double price;
    public String city;
    public String brand;
    public String model;
    public Integer date;
    public String banType;
    public String color;
    public String engine;
    public Integer mileage;
    public String transmission;
    public String drivetrain;
    public Boolean isNew;
    public Integer seatCount;
    public String sitation;
    public String description;

    public Announcement(String name, Double price, String city, String brand, String model, Integer date, String banType, String color, String engine, Integer mileage, String transmission, String drivetrain, Boolean isNew, Integer seatCount, String sitation, String description) {
        this.name = name;
        this.price = price;
        this.city = city;
        this.brand = brand;
        this.model = model;
        this.date = date;
        this.banType = banType;
        this.color = color;
        this.engine = engine;
        this.mileage = mileage;
        this.transmission = transmission;
        this.drivetrain = drivetrain;
        this.isNew = isNew;
        this.seatCount = seatCount;
        this.sitation = sitation;
        this.description = description;
    }

    @Override
    public String toString() {
        return "Announcement{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", city='" + city + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", date=" + date +
                ", banType='" + banType + '\'' +
                ", color='" + color + '\'' +
                ", engine='" + engine + '\'' +
                ", mileage=" + mileage +
                ", transmission='" + transmission + '\'' +
                ", drivetrain='" + drivetrain + '\'' +
                ", isNew=" + isNew +
                ", seatCount=" + seatCount +
                ", sitation='" + sitation + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}

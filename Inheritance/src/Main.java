//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        var car = new Car("2", "benzin", "automat", "mercedes", "maybach", "2025", "Berlin", "23000", 332000);
        System.out.println(car.showInfo());

        var motocycle = new Motorcycle("4.4", true, "mercedes", "maybach", "2025", "Frankfurt", "33000", 232000);
        System.out.println(motocycle.showInfo());

        var truck = new Truck("2", "2", "Kamaz", "EW23", "2024", "Berlin", "123000", 3323000);
        System.out.println(truck.showInfo());

        System.out.println("\nArrays:");
        Car[] cars = {
                new Car("3", "benzin", "automat", "mercedes", "maybach", "2025", "Berlin", "23000", 32000),
                new Car("4", "benzin", "manuel", "bmw", "maybach", "2023", "Berlin", "23000", 45000),
                new Car("2", "benzin", "automat", "chevrolet", "maybach", "2008", "Berlin", "23000", 18000)
        };

        for(int i = 0; i < cars.length; i++){
            System.out.println(cars[i].showInfo());
        }
        System.out.println();
        Truck[] trucks = {
                new Truck("4", "2", "Kamaz", "EW23", "2024", "Berlin", "123000", 3323000),
                new Truck("6", "3", "Kamaz", "EW23", "2024", "Berlin", "123000", 4323000)
        };

        for(int i = 0; i < trucks.length; i++){
            System.out.println(trucks[i].showInfo());
        }

        System.out.println();
        Motorcycle[] motocycles = {
                new Motorcycle("4.4", true, "mercedes", "maybach", "2025", "Frankfurt", "33000", 232000),
                new Motorcycle("4.4", true, "mercedes", "maybach", "2025", "Frankfurt", "33000", 232000),
                new Motorcycle("4.4", true, "mercedes", "maybach", "2025", "Frankfurt", "33000", 232000),
                new Motorcycle("4.4", true, "mercedes", "maybach", "2025", "Frankfurt", "33000", 232000)
        };

        for(int i = 0; i < motocycles.length; i++){
            System.out.println(motocycles[i].showInfo());
        }

        System.out.println("\nElectric car:");
        var electricCar = new ElectricCar("4", "benzin", "manuel", "changan", "q007", "2026", "Honkong", "0", 45000, "400 kWh", "2000");
        System.out.println(electricCar.showInfo());

        electricCar.print(2, 3, 4, 5, 6);
    }
}
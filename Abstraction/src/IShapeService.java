public interface IShapeService {
    Integer calculateArea();
    Integer calculatePerimeter();
    default void showInfo(){
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
    };
}

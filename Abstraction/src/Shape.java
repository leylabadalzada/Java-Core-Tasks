public abstract class Shape {
    public abstract Integer calculateArea();
    public abstract Integer calculatePerimeter();
    public void showInfo(){
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
    }
}

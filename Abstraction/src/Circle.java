public class Circle extends Shape{
    public Integer radius;

    public Circle(Integer radius) {
        this.radius = radius;
    }

    @Override
    public Integer calculateArea() {
        return (int) ((Math.pow(radius, 2) * Math.PI));
    }

    @Override
    public Integer calculatePerimeter() {
        return (int)(2 * Math.PI * radius);
    }

    @Override
    public void showInfo() {
        System.out.println("\nCircle: ");
        super.showInfo();
    }
}

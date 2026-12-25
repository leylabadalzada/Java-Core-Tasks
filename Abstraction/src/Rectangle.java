public class Rectangle extends Shape{
    public Integer height;

    public Rectangle(Integer height, Integer width) {
        this.height = height;
        this.width = width;
    }

    public Integer width;

    @Override
    public Integer calculateArea() {
        return height * width;
    }

    @Override
    public Integer calculatePerimeter() {
        return 2*(height + width);
    }

    @Override
    public void showInfo() {
        System.out.println("\nRectangle: ");
        super.showInfo();
    }
}

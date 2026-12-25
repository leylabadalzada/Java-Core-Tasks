public class CircleService implements IShapeService{
    Circle obj;

    public CircleService(Circle obj) {
        this.obj = obj;
    }

    @Override
    public Integer calculateArea() {
        return (int)(Math.PI * Math.pow(obj.radius, 2));
    }

    @Override
    public Integer calculatePerimeter() {
        return (int)(2 * Math.PI * obj.radius);
    }
}

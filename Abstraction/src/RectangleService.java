public class RectangleService implements IShapeService {
    Rectangle obj;
    public RectangleService(Rectangle obj) {
        this.obj = obj;
    }

    @Override
    public Integer calculateArea() {
        return obj.height * obj.width;
    }

    @Override
    public Integer calculatePerimeter() {
        return 2 * (obj.height + obj.width);
    }
}

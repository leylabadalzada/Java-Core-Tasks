//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(2),
                new Rectangle(2, 3),
                new Circle(3),
                new Rectangle(3, 4),
                new Rectangle(3,6)
        };


        IShapeService[] shapeServices = {
                new RectangleService(
                        new Rectangle(2, 3)
                ),
                new RectangleService(
                        new Rectangle(3, 4)
                ),
                new CircleService(
                        new Circle(3)
                ),
                new CircleService(
                        new Circle(4)
                )
        };

        for(var shape : shapeServices){
            shape.showInfo();
        }
    }
}
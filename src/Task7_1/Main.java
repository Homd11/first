package Task7_1;
import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[] args) {

        List<Rectangle> list1 = new ArrayList<>();
        Rectangle rect1 = new Rectangle();
        Rectangle rect2 = new Rectangle();
        list1.add(rect1);
        list1.add(rect2);

        List<Circle> list2 = new ArrayList<>();
        Circle c1 = new Circle();
        Circle c2 = new Circle();
        list2.add(c1);
        list2.add(c2);

        System.out.println("Drawing rectangles:");
        GenericTest.drawShapes(list1);

        System.out.println("\nDrawing circles:");
        GenericTest.drawShapes(list2);

        List<Shape> mixedList = new ArrayList<>();
        Rectangle rect3 = new Rectangle();
        Rectangle rect4 = new Rectangle();
        Circle c3 = new Circle();

        mixedList.add(rect3);
        mixedList.add(rect4);
        mixedList.add(c3);

        System.out.println("\nDrawing mixed shapes:");
        GenericTest.drawShapes(mixedList);
    }

}

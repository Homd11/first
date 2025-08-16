package Task7_1;
import java.util.List;

class GenericTest {
    public static void drawShapes(List<? extends Shape> lists) {
        for (Shape s : lists) {
            s.draw();
        }
    }
}

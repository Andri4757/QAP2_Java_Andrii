public class TestMyRectangle {
    public static void main(String[] args) {
        MyRectangle r = new MyRectangle(new MyPoint(0, 10), new MyPoint(5, 0));
        System.out.println(r);
        System.out.println("Width: " + r.getWidth());
        System.out.println("Height: " + r.getHeight());
        System.out.println("Area: " + r.getArea());
        System.out.println("Perimeter: " + r.getPerimeter());
        System.out.println("Center: " + r.getCenter());
    }
}

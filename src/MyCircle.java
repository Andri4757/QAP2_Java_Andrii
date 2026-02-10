public class MyCircle {
    private MyPoint center;
    private double radius;

    public MyCircle(MyPoint center, double radius) {
        this.center = new MyPoint(center);
        this.radius = radius;
    }

    public MyPoint getCenter() { return new MyPoint(center); }
    public double getRadius() { return radius; }

    public void setCenter(MyPoint center) { this.center = new MyPoint(center); }
    public void setRadius(double radius) { this.radius = radius; }

    public double getArea() { return Math.PI * radius * radius; }
    public double getCircumference() { return 2 * Math.PI * radius; }

    @Override
    public String toString() { return "MyCircle[center=" + center + ", radius=" + radius + "]"; }
}

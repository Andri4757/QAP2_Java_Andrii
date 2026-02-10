public class MyRectangle {
    private MyPoint topLeft;
    private MyPoint bottomRight;

    public MyRectangle(MyPoint topLeft, MyPoint bottomRight) {
        this.topLeft = new MyPoint(topLeft);
        this.bottomRight = new MyPoint(bottomRight);
    }

    public MyRectangle(double x1, double y1, double x2, double y2) {
        this.topLeft = new MyPoint(x1, y1);
        this.bottomRight = new MyPoint(x2, y2);
    }

    public MyPoint getTopLeft() { return new MyPoint(topLeft); }
    public MyPoint getBottomRight() { return new MyPoint(bottomRight); }

    public void setTopLeft(MyPoint p) { this.topLeft = new MyPoint(p); }
    public void setBottomRight(MyPoint p) { this.bottomRight = new MyPoint(p); }

    public double getWidth() { return Math.abs(bottomRight.getX() - topLeft.getX()); }
    public double getHeight() { return Math.abs(topLeft.getY() - bottomRight.getY()); }

    public double getArea() { return getWidth() * getHeight(); }
    public double getPerimeter() { return 2 * (getWidth() + getHeight()); }

    public MyPoint getCenter() {
        double cx = (topLeft.getX() + bottomRight.getX()) / 2.0;
        double cy = (topLeft.getY() + bottomRight.getY()) / 2.0;
        return new MyPoint(cx, cy);
    }

    @Override
    public String toString() {
        return "MyRectangle[topLeft=" + topLeft + ", bottomRight=" + bottomRight + "]";
    }
}

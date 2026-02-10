public class MyLine {
    private MyPoint begin;
    private MyPoint end;

    public MyLine(MyPoint begin, MyPoint end) {
        this.begin = new MyPoint(begin);
        this.end = new MyPoint(end);
    }

    public MyLine(double x1, double y1, double x2, double y2) {
        this.begin = new MyPoint(x1, y1);
        this.end = new MyPoint(x2, y2);
    }

    public MyPoint getBegin() { return new MyPoint(begin); }
    public MyPoint getEnd() { return new MyPoint(end); }

    public void setBegin(MyPoint p) { this.begin = new MyPoint(p); }
    public void setEnd(MyPoint p) { this.end = new MyPoint(p); }

    public double getBeginX() { return begin.getX(); }
    public double getBeginY() { return begin.getY(); }
    public double getEndX() { return end.getX(); }
    public double getEndY() { return end.getY(); }

    public void setBeginX(double x) { begin.setX(x); }
    public void setBeginY(double y) { begin.setY(y); }
    public void setEndX(double x) { end.setX(x); }
    public void setEndY(double y) { end.setY(y); }

    public double getLength() { return begin.distance(end); }

    @Override
    public String toString() { return "MyLine[begin=" + begin + ", end=" + end + "]"; }
}

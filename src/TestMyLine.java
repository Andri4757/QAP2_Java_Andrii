public class TestMyLine {
    public static void main(String[] args) {
        MyLine line1 = new MyLine(0, 0, 3, 4);
        System.out.println(line1);
        System.out.println("Length: " + line1.getLength());

        MyPoint a = new MyPoint(10, 10);
        MyPoint b = new MyPoint(13, 14);
        MyLine line2 = new MyLine(a, b);
        System.out.println(line2);
        System.out.println("Length: " + line2.getLength());

        line2.setBeginX(20);
        line2.setEndY(30);
        System.out.println("After changes: " + line2);
    }
}

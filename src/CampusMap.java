import java.util.ArrayList;

public class CampusMap {
    private ArrayList<MyLine> walkways;
    private ArrayList<MyRectangle> buildings;
    private ArrayList<MyCircle> fountains;

    public CampusMap() {
        walkways = new ArrayList<>();
        buildings = new ArrayList<>();
        fountains = new ArrayList<>();
    }

    public void addBuilding(MyRectangle building) {
        buildings.add(building);
    }

    public void addWalkway(MyRectangle from, MyRectangle to) {
        if (!buildings.contains(from) || !buildings.contains(to)) {
            System.out.println("Error: Both buildings must be added before creating a walkway.");
            return;
        }
        MyPoint c1 = from.getCenter();
        MyPoint c2 = to.getCenter();
        walkways.add(new MyLine(c1, c2));
    }

    public void addFountain(MyCircle fountain) {
        fountains.add(fountain);
    }

    public double calculateTotalWalkwayLength() {
        double sum = 0;
        for (MyLine w : walkways) sum += w.getLength();
        return sum;
    }

    public double calculateTotalFountainArea() {
        double sum = 0;
        for (MyCircle f : fountains) sum += f.getArea();
        return sum;
    }

    public boolean isWalkwayFromTo(MyRectangle fromBuilding, MyRectangle toBuilding) {
        if (!buildings.contains(fromBuilding) || !buildings.contains(toBuilding)) return false;

        MyPoint fromC = fromBuilding.getCenter();
        MyPoint toC = toBuilding.getCenter();

        for (MyLine w : walkways) {
            MyPoint b = w.getBegin();
            MyPoint e = w.getEnd();
            boolean direct = samePoint(b, fromC) && samePoint(e, toC);
            boolean reverse = samePoint(b, toC) && samePoint(e, fromC);
            if (direct || reverse) return true;
        }
        return false;
    }

    private boolean samePoint(MyPoint p1, MyPoint p2) {
        double eps = 1e-6;
        return Math.abs(p1.getX() - p2.getX()) < eps && Math.abs(p1.getY() - p2.getY()) < eps;
    }
}

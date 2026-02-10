public class TestCampusMap {
    public static void main(String[] args) {
        CampusMap map = new CampusMap();

        MyRectangle scienceHall = new MyRectangle(400, 700, 600, 500);
        MyRectangle library = new MyRectangle(100, 900, 250, 750);

        MyRectangle lecture1 = new MyRectangle(700, 300, 760, 240);
        MyRectangle lecture2 = new MyRectangle(770, 300, 830, 240);
        MyRectangle lecture3 = new MyRectangle(700, 230, 760, 170);
        MyRectangle lecture4 = new MyRectangle(770, 230, 830, 170);
        MyRectangle lecture5 = new MyRectangle(735, 160, 795, 100);

        map.addBuilding(scienceHall);
        map.addBuilding(library);
        map.addBuilding(lecture1);
        map.addBuilding(lecture2);
        map.addBuilding(lecture3);
        map.addBuilding(lecture4);
        map.addBuilding(lecture5);

        MyCircle fountain = new MyCircle(new MyPoint(500, 500), 25);
        map.addFountain(fountain);

        map.addWalkway(scienceHall, library);
        map.addWalkway(scienceHall, lecture1);
        map.addWalkway(scienceHall, lecture2);
        map.addWalkway(scienceHall, lecture3);
        map.addWalkway(scienceHall, lecture4);
        map.addWalkway(scienceHall, lecture5);
        map.addWalkway(library, lecture1);

        System.out.println("Total walkway length: " + map.calculateTotalWalkwayLength());
        System.out.println("Total fountain area: " + map.calculateTotalFountainArea());

        System.out.println("Walkway Science -> Library? " + map.isWalkwayFromTo(scienceHall, library));
        System.out.println("Walkway Library -> Lecture5? " + map.isWalkwayFromTo(library, lecture5));
    }
}

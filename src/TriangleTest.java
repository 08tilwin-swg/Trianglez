public class TriangleTest {
    public static void main(String[] args){
        // 1: Test Point-class
        Point p1 = new Point(3,4);
        Point p2 = new Point(-3,-4);
        // 1a: Check if distanceToOrigo is the same on both
        System.out.println("Check if distance to origo is same:");
        System.out.println(p1.distanceToOrigo() == 5);
        System.out.println(p2.distanceToOrigo() == 5);
        // 1b: Move point vertically and check
        System.out.println("Move p1 vertically:");
        p1.moveVertical(3);
        System.out.println(p1.getYValue() == 7);
        p1.setYValue(4);
        p1.moveVertical(-3);
        System.out.println(p1.getYValue() == 1);
        // 1c: Move point horizontally and check
        System.out.println("Move p1 horizontally:");
        p1.moveHorizontal(3);
        System.out.println(p1.getXValue() == 6);
        p1.setXValue(3);
        p1.moveHorizontal(-3);
        System.out.println(p1.getXValue() == 0);

        // 2: Test Line-class
        Point p3 = new Point(-1,-1);
        Point p4 = new Point(2,2);
        Line line1 = new Line(p3, p4);
        // 2a: Check if distance is correct
        System.out.println("Check if line-distance is correct:");
        System.out.println(line1.lineLength() == Math.sqrt(18));
        // 2b: Check if scaleLine works
        line1.scaleLine(2);
        System.out.println("Check if scaling works:");
        System.out.println(line1.lineLength() == Math.sqrt(72));
        // 2c: Check if isLineParallel works
        Line line2 = new Line(new Point(0,0), new Point(3,3));
        Line line3 = new Line(new Point(0,0), new Point(5,0));
        System.out.println("Check that line is/isn't parallel;");
        System.out.println(line1.isLineParallel(line2) == "The lines are parallel");
        System.out.println(line1.isLineParallel(line2) == "The lines are parallel");
    }
}

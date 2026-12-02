public class Main{
    public static void main(String[] args){
        Point firstPoint = new Point(6, 7);
        Point secondPoint = new Point(6, 9);
        Point thirdPoint = new Point(2, 1);
        Line firstLine = new Line(firstPoint, secondPoint);
        RightAngledTriangle firstTri = new RightAngledTriangle(firstPoint, 3, 6);
        System.out.println(firstTri.toString());
        System.out.println("Circumference: "+firstTri.circumference());
        System.out.println("Area: "+firstTri.getArea());
        firstTri.changeCoords(3,5,3);
        System.out.println(firstTri.toString());
        System.out.println("Circumference: "+firstTri.circumference());
        System.out.println("Area: "+firstTri.getArea());
        IsoscelesTriangle tri1 = new IsoscelesTriangle(firstPoint, 10, 5);
        System.out.println(tri1.circumference());
        System.out.println(tri1.toString());
    }
}
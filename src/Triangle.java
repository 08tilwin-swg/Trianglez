public abstract class Triangle implements Printable{
    protected Point startPoint;
    protected Point middlePoint;
    protected Point endPoint;

    Triangle(Point point1, Point point2, Point point3) {
        this.startPoint = point1;
        this.middlePoint = point2;
        this.endPoint = point3;
    }

    public Triangle() {
        this.startPoint = new Point(0, 0);
        this.middlePoint = new Point(1, 1);
        this.endPoint = new Point(2, 0);
    }

    //public abstract double[] getAngles();

    public double circumference() {
        double length1 = this.getLineLength(this.startPoint, this.middlePoint);
        double length2 = this.getLineLength(this.middlePoint, this.endPoint);
        double length3 = this.getLineLength(this.endPoint, this.startPoint);
        return (length1 + length2 + length3);
    }

    private double getLineLength(Point point1, Point point2) {
        Line line = new Line(point1, point2);
        double length = line.lineLength();
        return length;
    }

    public void changeCoords(int point, double xVal, double yVal) {
        if (point == 1) {
            this.startPoint.setXValue(xVal);
            this.startPoint.setYValue(yVal);
        }
        if (point == 2) {
            this.middlePoint.setXValue(xVal);
            this.middlePoint.setYValue(yVal);
        }
        if (point == 3) {
            this.endPoint.setXValue(xVal);
            this.endPoint.setYValue(yVal);
        }
    }

    @Override
    public String toString() {
        String coords = "The triangle's coordinates: ";
        for (int i = 1; i < 4; i++) {
            coords += "(" + getXCoord(i) + " , " + getYCoord(i) + ") ";
        }
        return coords;
    }

    private double getXCoord(int point) {
        if (point == 1) {
            return this.startPoint.getXValue();
        }
        if (point == 2) {
            return this.middlePoint.getXValue();
        }
        if (point == 3) {
            return this.endPoint.getXValue();
        }
        return 0;
    }

    private double getYCoord(int point) {
        if (point == 1) {
            return this.startPoint.getYValue();
        }
        if (point == 2) {
            return this.middlePoint.getYValue();
        }
        if (point == 3) {
            return this.endPoint.getYValue();
        }
        return 0;
    }

    public double getArea() {
        double s = this.circumference() / 2;
        double a = this.getLineLength(this.startPoint, this.middlePoint);
        double b = this.getLineLength(this.middlePoint, this.endPoint);
        double c = this.getLineLength(this.endPoint, this.startPoint);
        double area = Math.pow((s * (s - a) * (s - b) * (s - c)), 0.5);
        return area;
    }

}
public class Point implements Printable{
    private double xValue;
    private double yValue;

    Point(double x, double y){
        this.xValue = x;
        this.yValue = y;
    }

    public double distanceToOrigo(){
        double aSquare = Math.pow((this.xValue - 0), 2);
        double bSquare = Math.pow((this.yValue - 0), 2);
        double cSquare = aSquare + bSquare;
        return Math.pow(cSquare, 0.5);
    }

    public void moveHorizontal(int xVal){
        if (xVal > 100 || xVal < -100){
            xVal = 100;
        }
        this.xValue += xVal;
    }

    public void moveVertical(int yVal){
        if (yVal > 100 || yVal < -100){
            yVal = 100;
        }
        this.yValue += yVal;
    }

    @Override
    public String toString() {
        return "Point's coordinates: (" + this.xValue + " , " + this.yValue + ")";
    }

    public double getXValue() {
        return this.xValue;
    }

    public double getYValue() {
        return this.yValue;
    }

    public void setXValue(double xValue) {
        this.xValue = xValue;
    }

    public void setYValue(double yValue) {
        this.yValue = yValue;
    }
}

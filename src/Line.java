public class Line implements Printable{
    private Point startPoint;
    private Point endPoint;

    Line(Point point1, Point point2){
        this.startPoint = point1;
        this.endPoint = point2;
    }

    public double lineLength(){
        double aSquare = Math.pow((this.endPoint.getXValue() - this.startPoint.getXValue()), 2);
        double bSquare = Math.pow((this.endPoint.getYValue() - this.startPoint.getYValue()), 2);
        double cSquare = aSquare + bSquare;
        return Math.pow(cSquare, 0.5);
    }

    public void scaleLine(double scale){
        double xMiddle = (this.startPoint.getXValue() + this.endPoint.getYValue()) / 2;
        double yMiddle = (this.startPoint.getYValue() + this.endPoint.getYValue()) / 2;
        scaleEachPoint(startPoint, xMiddle, yMiddle, scale);
        scaleEachPoint(endPoint, xMiddle, yMiddle, scale);
    }

    private void scaleEachPoint(Point point, double xM, double yM, double scale){
        point.setXValue(xM + (point.getXValue() - xM)*scale);
        point.setYValue(yM + (point.getYValue() - yM)*scale);
    }

    public String isLineParallel(Line line2){
        double slope1 = ((this.endPoint.getYValue() - this.startPoint.getYValue()) / (this.endPoint.getXValue() - this.startPoint.getXValue()));
        double slope2 = ((line2.endPoint.getYValue() - line2.startPoint.getYValue()) / (line2.endPoint.getXValue() - line2.startPoint.getXValue()));
        if (slope1 == slope2){
            return "The lines are parallel";
        }
        else {
            return "The lines are NOT parallel";
        }
    }

    @Override
    public String toString() {
        return "Line's coordinates: ("+this.startPoint.getYValue()+" , "
                +this.startPoint.getYValue() +") (" +this.startPoint.getYValue()+" , "
                +this.startPoint.getYValue()+")";
    }

    public Point getStartPoint() {
        return startPoint;
    }

    public Point getEndPoint() {
        return endPoint;
    }
}

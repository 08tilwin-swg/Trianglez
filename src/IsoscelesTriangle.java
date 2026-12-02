public class IsoscelesTriangle extends Triangle{
    double base;
    double height;

    IsoscelesTriangle(Point corner, double base, double height){
        this.startPoint = corner;
        this.middlePoint = new Point(corner.getXValue()+base, corner.getYValue());
        this.endPoint = new Point(corner.getXValue()+(base/2), corner.getYValue()+height);
        this.base = base;
        this.height = height;
    }

    @Override
    public String toString(){
        String baseString = super.toString();
        double angle = Math.atan(height/(base/2)); //calculates the base angle in radians
        String totalString = baseString + "with base angle: " + Math.toDegrees(angle) + " degrees"; //converts it to degrees
        return totalString;
    }
}

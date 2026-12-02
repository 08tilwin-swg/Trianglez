public class RightAngledTriangle extends Triangle{
    private double base;
    private double height;

    RightAngledTriangle(Point corner, double base, double height){
        this.startPoint = corner;
        this.middlePoint = new Point(corner.getXValue()+base, corner.getYValue());
        this.endPoint = new Point(corner.getXValue(), corner.getYValue()+height);
        this.base = base;
        this.height = height;
    }

    public double[] getAngles(){
        double corner1 = Math.atan(height/base); //calculates the angles in radians
        double corner2 = Math.atan(base/height);
        double[] angles = {90, Math.toDegrees(corner1), Math.toDegrees(corner2)}; //converts it to degrees
        return angles;
    }
}

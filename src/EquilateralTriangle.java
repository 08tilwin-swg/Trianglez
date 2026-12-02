public class EquilateralTriangle extends Triangle{

    EquilateralTriangle(Point corner, double base){
        this.startPoint = corner;
        this.middlePoint = new Point(corner.getXValue()+base, corner.getYValue());
        this.endPoint = new Point(corner.getXValue()+(base/2),base*Math.sin(60));
    }
}

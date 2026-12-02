public class ScaleneTriangle extends Triangle {

    ScaleneTriangle(Point point1, Point point2, Point point3){
        this.startPoint = point1;
        this.middlePoint = point2;
        this.endPoint = point3;
        checkSides();
    }
    private void checkSides(){
        Line line1 = new Line(this.startPoint, this.middlePoint);
        Line line2 = new Line(this.middlePoint, this.endPoint);
        Line line3 = new Line(this.endPoint, this.startPoint);
        double lineLength1 = line1.lineLength();
        double lineLength2 = line2.lineLength();
        double lineLength3 = line3.lineLength();
        if (lineLength1 != lineLength2 && lineLength1 != lineLength3 && lineLength2 != lineLength3){
        } else if (lineLength1 == lineLength2){
            changeSides(line1, line3);
            this.startPoint = line1.getStartPoint();
            this.middlePoint = line1.getEndPoint();
        } else if (lineLength1 == lineLength3){
            changeSides(line1, line2);
            this.startPoint = line1.getStartPoint();
            this.middlePoint = line1.getEndPoint();
        } else if (lineLength2 == lineLength3){
            changeSides(line2, line1);
            this.middlePoint = line2.getStartPoint();
            this.endPoint = line2.getEndPoint();
        }
    }
    private void changeSides(Line changeLine, Line thirdLine){
        changeLine.scaleLine(1.5);
        if (changeLine == thirdLine){ //makes sure the changed line isn't same as the third line
            changeLine.scaleLine(1.5);
        }
    }
}

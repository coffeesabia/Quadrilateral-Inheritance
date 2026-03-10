//Quadrilateral.java

public class Quadrilateral {    // Superclass
    private Point point;
    private Point point1;
    private Point point2;
    private Point point3;

    // Create one constructor that accepts eight numbers of type double (four x,y pairs) and creates 4 points.
    public Quadrilateral(double x, double y, double x1, double y1, double x2, double y2, double x3, double y3) {
        point = new Point(x, y);
        point1 = new Point(x1, y1);
        point2 = new Point(x2, y2);
        point3 = new Point(x3, y3);
    }

    // Create a separate method to access each of the four points. (i.e. getPoint1(), getPoint2(), getPoint3()  getPoint4()
    public Point getPoint1() {
        return point;
    }
    public Point getPoint2() {
        return point1;
    }
    public Point getPoint3() {
        return point2;
    }
    public Point getPoint4() {
        return point3;
    }

    // Create a returnCoordsAsString method which returns the four pair of coordinates
    public String returnCoordsAsString() {
        return String.format("%s, %s, %s, %s", getPoint1(), getPoint2(), getPoint3(), getPoint4());
    }

    // Create a toString method which returns a String with the four coordinates pairs in a printable form as shown in the sample output.
    public String toString() {
        return String.format("Coordinates of quadrilateral are%s%n" , returnCoordsAsString());
    }

}

class Point {  // Helper to Quadrilateral
    //Includes x and y coordinates as type double instance variables
    private double x;
    private double y;

    //Includes a default constructor
    public Point() {
        setX(0.0);
        setY(0.0);
    }

    // a constructor with an x and y coordinate.
    public Point(double tempX, double tempY) {
        x = tempX;
        y = tempY;
    }

    public double getX() { //accessor
        return x;
    }
    public double getY() { //accessor
        return y;
    }
    public void setX(double xTemp) { //mutator
        x = xTemp;
    }
    public void setY(double yTemp) { //mutator
        y = yTemp;
    }

    //The toString method returns a String with the points in the format (x,y)
    public String toString(){
        return String.format("(%.2f,%.2f)", x, y);
    }
}

class Trapezoid extends Quadrilateral { //a subclass of Quadrilateral
    // Has one additional variable height
    private double height;

    //Has a single constructor with the 8 values (4 (x,y) pairs) that uses super(…) to create the trapezoid.
    //(Assume two of the sides are parallel to either the x-axis or y-axis.)
    public Trapezoid(double x1, double y1, double x2, double y2,
                     double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
        height = getHeight();
    }

    // A method getHeight that calculates and returns the height.

    public double getHeight() {
        // top and bottom are horizontal
        if (getPoint1().getY() == getPoint2().getY()) {
            return Math.abs(getPoint1().getY() - getPoint4().getY());
        }
        // left and right are vertical
        else {
            return Math.abs(getPoint1().getX() - getPoint2().getX());
        }
    }

        // A method getSumOfTwoSides that returns a double.
    //Here is this method:
    // return the sum of the trapezoid's two sides
    public double getSumOfTwoSides() {
        if (getPoint1().getY() == getPoint2().getY()) {
            return Math.abs(getPoint1().getX() - getPoint2().getX()) +
            Math.abs(getPoint3().getX() - getPoint4().getX());
        }
        else {
             return Math.abs(getPoint2().getX() - getPoint3().getX()) +
             Math.abs(getPoint4().getX() - getPoint1().getX());
        }
    }

    // A method getArea that returns the area of the trapezoid as a double.
    public double getArea(){
        double area;
        area = (getSumOfTwoSides() * height)/2.0;
        return area;
    }

    // Create a toString method which returns a String with the four coordinates pairs
    // as well as the height and area of the trapezoid in a printable form as shown in the sample output.
        public String toString() {
            return String.format("Coordinates of Trapezoid are: %s%n" +
                            "Height: %.2f    Area: %.2f%n",
                            returnCoordsAsString(), getHeight(), getArea());
        }
}

class  Parallelogram extends Trapezoid {    //a subclass of Trapezoid
    // Has a single constructor with the 8 values (4 (x,y) pairs) that uses super(…) to create the parallelogram.
    public Parallelogram(double x1, double y1, double x2, double y2,
                         double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    //Has a method getWidth that returns the width. Use this:
    // return width of parallelogram
    public double getWidth() {
      if (getPoint1().getY() == getPoint2().getY()) {
         return Math.abs(getPoint1().getX() - getPoint2().getX());
      }
      else {
         return Math.abs(getPoint2().getX() - getPoint3().getX());
      }
    }

    // Create a toString method which returns a String with the four coordinates pairs
    //as well as the width, height and area of the parallelogram in a printable form as shown in the sample output.
    public String toString() {
        return String.format("Coordinates of parallelogram are %s%n" +
                "Width: %.2f    Height: %.2f    Area: %.2f%n",
                returnCoordsAsString(), getWidth(), getHeight(), getArea());
    }
}

class Rectangle extends Parallelogram {    //a subclass of Parallelogram (15)
    //Has a single constructor with the 8 values (4 (x,y) pairs)
    // that uses super(…) to create the rectangle.
    //(Assume two of the sides are parallel to either the x-axis or y-axis.)
    public Rectangle(double x1, double y1, double x2, double y2,
                         double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    // Create a toString method which returns a String with the four coordinates pairs
    // as well as the width, height and area of the rectangle in a printable form as shown in the sample output.
   public String toString(){
        return String.format("Coordinates of Rectangle are %s%n" +
                        "Width: %.2f    Height: %.2f    Area: %.2f%n",
                returnCoordsAsString(), getWidth(), getHeight(), getArea());
    }
}

class Square extends Rectangle {    // a subclass of Rectangle (15)
    public Square(double x1, double y1, double x2, double y2,
                     double x3, double y3, double x4, double y4) {
        super(x1, y1, x2, y2, x3, y3, x4, y4);
    }

    // Create a toString method which returns a String with the four coordinates pairs
    // as well as the width, height and area of the square in a printable form as shown in the sample output.
    public String toString(){
        return String.format("Coordinates of Square are %s%n" +
                        "Sides: %.2f    Area: %.2f%n",
                returnCoordsAsString(),getWidth(), getArea());
    }
}

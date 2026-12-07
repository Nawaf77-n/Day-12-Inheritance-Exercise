public class Rectangle extends Shape {

    private double width;
    private double length;

    public Rectangle () {
        width = 1.0;
        length = 1.0;
    }

    public Rectangle (double width, double length) {
        this.width = width;
        this.length = length;
    }

    public Rectangle(double width, double length, String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.length = length;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getWidth() {
        return width;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getLength() {
        return length;
    }

    public double getArea () {
        return getWidth() * getLength();
    }

    public double getPerimeter () {
        return 2 * (getWidth() + getLength());
    }

    public String toString () {
        return "A rectangle with width = " + getWidth() +
                " and length = " + getLength() + ", area = " + getArea() +
                ", perimeter = " + getPerimeter() +
                " which is a subclass of " + super.toString();
    }

}

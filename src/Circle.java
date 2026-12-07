public class Circle extends Shape {

    private double radius;

    public Circle () {
        radius = 1.0;
    }

    public Circle (double radius) {
        this.radius = radius;
    }

    public Circle (double radius, String color, boolean filled) {
        super(color, filled);
        this.radius = radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public void setColor(String color) {
        super.setColor(color);
    }

    @Override
    public String getColor() {
        return super.getColor();
    }

    public double getArea () {
        return 3.14 * (getRadius() * getRadius());
    }

    public double getPerimeter () {
        return 2 * 3.14 * getRadius();
    }

    public String toString () {
        return "A circle with radius = " + getRadius() +
                ", Area = " + getArea() + ", Perimeter = " + getPerimeter() +
                ", " + "which is a subclass of " + super.toString();
    }

}

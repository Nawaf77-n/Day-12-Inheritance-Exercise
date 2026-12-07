public class Square extends Rectangle {

    public Square () {
        super();
    }

    public Square (double side) {
        super (side, side);
    }

    public Square (double side, String color, boolean filled) {
        super(side, side, color, filled);

    }

    public String toString () {
        return "A square with side = " + getWidth() +
                ", area = " + getArea() + ", perimeter = " +
                getPerimeter() + " which is a subclass of " + super.toString();
    }

}

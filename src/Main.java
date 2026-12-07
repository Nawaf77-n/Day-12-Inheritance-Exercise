
public class Main {
    public static void main(String[] args) {
        Shape s1 = new Shape("red", true);
        Shape s2 = new Shape("Blue", false);
        Shape s3 = new Shape();

        System.out.println(s1.toString());
        System.out.println(s2.toString());
        System.out.println(s3.toString());

        System.out.println("-------------------------");

        Circle c1 = new Circle(5, "yellow" , true);
        Circle c2 = new Circle(4, "purple", false);
        Circle c3 = new Circle(4);

        System.out.println(c1.toString());
        System.out.println(c2.toString());
        System.out.println(c3.toString());

        System.out.println("----------------------------");

        Rectangle r1 = new Rectangle(3, 3, "gray", false);
        Rectangle r2 = new Rectangle(2, 5);
        Rectangle r3 = new Rectangle();

        System.out.println(r1.toString());
        System.out.println(r2.toString());
        System.out.println(r3.toString());

        System.out.println("----------------------------");

        Square sq1 = new Square(3, "Silver", false);
        Square sq2 = new Square(4);
        Square sq3 = new Square();

        System.out.println(sq1.toString());
        System.out.println(sq2.toString());
        System.out.println(sq3.toString());







    }
}
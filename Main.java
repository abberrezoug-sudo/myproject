public class Main {
    public static void main(String[] args) {
        Shape shape = new Shape();
        System.out.println(shape);

        Circle circle = new Circle(2.5, "blue", false);
        System.out.println(circle);
        System.out.println("Circle area = " + circle.getArea());
        System.out.println("Circle perimeter = " + circle.getPerimeter());

        Rectangle rectangle = new Rectangle(3.0, 4.5, "green", true);
        System.out.println(rectangle);
        System.out.println("Rectangle area = " + rectangle.getArea());
        System.out.println("Rectangle perimeter = " + rectangle.getPerimeter());

        Square square = new Square(5.0, "yellow", true);
        System.out.println(square);
        System.out.println("Square side = " + square.getSide());
        System.out.println("Square area = " + square.getArea());

        MyComplex c1 = new MyComplex(3, 4);
        MyComplex c2 = new MyComplex(1, -2);
        System.out.println(c1 + " + " + c2 + " = " + c1.addNew(c2));

        c1.setValue(3, 4);
        System.out.println(c1 + " - " + c2 + " = " + c1.subtractNew(c2));

        c1.setValue(3, 4);
        System.out.println(c1 + " * " + c2 + " = " + c1.multiply(new MyComplex(1, -2)));

        c1.setValue(3, 4);
        System.out.println(c1 + " / " + c2 + " = " + c1.divide(new MyComplex(1, -2)));

        c1.setValue(3, 4);
        System.out.println("conjugate(" + c1 + ") = " + c1.conjugate());
    }
}

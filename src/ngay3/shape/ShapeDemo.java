package ngay3.shape;


abstract class Shape {
    public abstract double area();
    public abstract double perimeter();

    @Override
    public String toString() {
        return String.format("%s | S=%.2f | P=%.2f",
                getClass().getSimpleName(), area(), perimeter());

    }
}

class   Circle extends Shape{
    private final double r;

    Circle(double r) {
        if (r <= 0) {
            throw new IllegalArgumentException("Bán kính phải > 0, nhận: " + r);
        }
        this.r = r;
    }

    @Override
    public double area() {
        return Math.PI * r * r;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * r;
    }
}

class Rectangle extends Shape{
    private final double w;
    private final double h;

    Rectangle(double w, double h) {
        if (w <= 0 || h <= 0) {
            throw new IllegalArgumentException("Chiều rộng và chiều cao phải > 0, nhận: " + w + ", " + h);
        }
        this.w = w;
        this.h = h;
    }

    @Override
    public double area() {
        return w * h;
    }

    @Override
    public double perimeter() {
        return 2 * (w + h);
    }
}
class Square extends Rectangle {
    Square(double a) {
        super(a, a);
    }
}


public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(5), new Rectangle(3, 4), new Square(2) };

        double tong = 0;
        Shape max = shapes[0];

        for (Shape s : shapes) {
            System.out.println(s);   // tự gọi toString()
            // TODO 8a: cộng diện tích của s vào tong
            tong += s.area();
            // TODO 8b: nếu diện tích của s lớn hơn diện tích của max → max = s
            if (s.area() > max.area()) {
                max = s;
            }
        }

        System.out.printf("Tổng S = %.2f%n", tong);
        System.out.println("Lớn nhất: " + max);
    }
}

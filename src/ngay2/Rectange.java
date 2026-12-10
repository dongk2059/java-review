package ngay2;

public class Rectange {
    private double width;
    private double height;

    public Rectange(double width, double height) {
        setWidth(width);
        setHeight(height);
    }

    public Rectange(double side) {
        this(side, side);
    }

    public double getWidth() {
        return width;
    }



    public void setWidth(double width) {
        if(width <= 0) throw new IllegalArgumentException("Chiều rộng phải > 0");
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height <= 0) throw new IllegalArgumentException("Chiều cao phải > 0");
        this.height = height;
    }

    public double area() {
        return width * height;
    }
    public double perimeter() {
        return 2 * (width + height);
    }
    @Override
    public String toString() {
        return "Rectangle(" + width + ", " + height + ")";
    }

    public static void main(String[] args) {
        Rectange r1 = new Rectange(4, 5);
        Rectange r2 = new Rectange(3);
        System.out.println(r1 + " area=" + r1.area() + " perimeter=" + r1.perimeter());
        System.out.println(r2 + " area=" + r2.area() + " perimeter=" + r2.perimeter());
// new Rectangle(-2, 5);   ← bật lên phải ra exception
    }
}

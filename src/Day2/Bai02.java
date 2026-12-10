package Day2;

public class Bai02 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(4, 5);
        Rectangle r2 = new Rectangle();      // mặc định 1 x 1
        Rectangle r3 = new Rectangle(3, 3);

        Rectangle[] list = {r1, r2, r3};
        for (Rectangle r : list) {
            System.out.println(r + " | S = " + r.area() + " | P = " + r.perimeter() + " | vuông? " + r.isSquare());
        }

        System.out.println("--- Test trường hợp lỗi ---");
        try {
            new Rectangle(-2, 5);
            System.out.println("❌ Không báo lỗi!");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ " + e.getMessage());
        }
        try {
            r1.setHeight(0);
            System.out.println("❌ Không báo lỗi!");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ " + e.getMessage());
        }
    }



    }
    class Rectangle {
        private double width;
        private double height;

        public Rectangle(double width, double height){
            setWidth(width);
            setHeight(height);

        }
        public Rectangle(){
            this(1,1);
        }

        public double area(){
            return width * height;
        }

        public double perimeter(){
            return (width * height) * 2;
        }

        public boolean isSquare(){
            return width == height;
        }

        public double getHeight() {
            return height;
        }

        public double getWidth() {
            return width;
        }

        public void setHeight(double height) {
            if(height <= 0) throw new IllegalArgumentException("Chiều rộng phải > 0");
            this.height = height;
        }

        public void setWidth(double width) {
            if(width <= 0) throw new IllegalArgumentException("Chiều cao phải > 0");
            this.width = width;
        }

        @Override
        public String toString() {
            return "Rectangle " + width + " x " + height;
        }
    }



package Day2;

public class Bai04 {
    public static void main(String[] args) {
        System.out.println("Ban đầu: " + Counter.getCount());

        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println("Tổng số object: " + Counter.getCount());
    }}
    class Counter{
        private static int count;
        private final int id;

        public Counter(){
            count++;
            this.id = count;
        }

        public int getId() {
            return id;
        }

        public static int getCount() {
            return count;
        }
        @Override
        public String toString(){
            return "Counter #" + id;
        }
    }



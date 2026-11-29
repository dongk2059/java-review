package Day1;

public class Bai03 {
    public  static int demNguyenAm(String str){
        int count = 0;
        String lower = str.toLowerCase();

        for (int i =0; i < str.length();  i++){
            char ch = lower.charAt(i);
            if(ch == 'a'|| ch == 'e' || ch == 'i' || ch == 'u' || ch == 'o'){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String text = "Hello World";
        System.out.println("Số nguyên âm: " +demNguyenAm(text));

    }
}

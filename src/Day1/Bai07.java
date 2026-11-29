package Day1;

public class Bai07 {
    public static boolean chuoiDoiXung(String str){
        StringBuilder result = new StringBuilder();
        for (int i= str.length() -1; i >= 0; i--){
            result.append(str.charAt(i));
        }
        return result.toString().equals(str);


    }


    public static void main(String[] args) {
        System.out.println(chuoiDoiXung("level"));

    }
}

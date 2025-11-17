package lessonn15;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        HashMap<String, String> users= new HashMap<>();
        users.put("Orxan","1234" );
        users.put("Aygun","abcd");
        users.put("Murad","1111");
        Scanner sc = new Scanner(System.in);
        System.out.println("Istifadeci adini daxil edin:");
        String username = sc.nextLine();
        System.out.println("Parolu daxil edin:");
        String password = sc.nextLine();
        if (users.containsKey(username) && users.get(username).equals(password)){
            System.out.println("Giris ugurludur ! Xos geldiniz " +username+" ! ");
        }else {
            System.out.println("Yanlis istifadeci adi ve ya parol !");
        }
        sc.close();
    }
}

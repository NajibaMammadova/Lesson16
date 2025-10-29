package Taskk;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Filee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Yaradilacaq faylin adini daxil edin: ");
        String fileName = sc.nextLine();
        File file = new File(fileName);
        try {
            if (file.exists()) {
                boolean created = file.createNewFile();
                if (created) {
                    System.out.println("Fayl yaradildi: " + file.getName());
                } else {
                    System.out.println("Fayl yaradila bilmedi : ");
                }
            }else  {
                System.out.println("Fayl artiq movcuddur : ");
                System.out.println("Faylin olcusu : "+file.length()+"bayt");
            }
        }catch (IOException e) {
            System.out.println("Xeta bas verdi: "+e.getMessage());
        }
        sc.close();
    }
}

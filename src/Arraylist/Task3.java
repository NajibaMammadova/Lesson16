package Arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        ArrayList<String> books =new ArrayList<>();
        books.add("Eli ve Nino");
        books.add("Cinayet ve ceza");
        books.add("Qurur ve qerez");
        books.add("Kucuk prens");
        Scanner input = new Scanner(System.in);
        System.out.print("Axtardiginiz kitabin adini daxil edin: ");
        String book = input.nextLine();
        if(books.contains(book)){
            System.out.println("Kitab tapildi");
        }
        else{
            System.out.println("Kitab movcud deyil");
        }
        input.close();
    }
}

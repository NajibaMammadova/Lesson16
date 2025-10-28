package Arraylist;

import java.util.ArrayList;

public class Task2 {
    public static void main(String[] args) {
        ArrayList<String> menu = new ArrayList<>();
        menu.add("Dolma");
        menu.add("Plov");
        menu.add("Qutab");
        menu.add("Kabab");
        System.out.println("Menyudaki yemeklerin sayi:" + menu.size());
        System.out.println("Hazirki menyu:" + menu);
        menu.add("Dusbere");
        System.out.println("\n Yeni yemek elave olunduqdan sonra menyu:" + menu);
        System.out.println("Yenilenmis menyu sayi:" + menu.size());
    }
}

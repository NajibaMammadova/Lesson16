package Arraylist;

import java.util.ArrayList;

public class Task1 {
    public static void main(String[] args) {
        ArrayList<String> team = new ArrayList <>();
        team.add("Akif");
        team.add("Murad");
        team.add("Cemil");
        team.add("Arif");
        System.out.println("Komandadaki oyuncular:");
        System.out.println(team);
        team.remove("Arif");
        System.out.println("\n Arif cixarildiqdan sonra komanda:");
        System.out.println(team);
    }
}

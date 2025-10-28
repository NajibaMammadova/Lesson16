package LinkedList;

import java.util.LinkedList;

public class Task4 {
    public static void main(String[] args) {
        LinkedList<String> print = new LinkedList<>();
        print.add("Model A");
        print.add("Model B");
        print.add("Model C");
        System.out.println("Printer modelleri:" + print);
        print.removeLast();
        System.out.println("Son model legv olduqdan sonra:" + print);
    }
}

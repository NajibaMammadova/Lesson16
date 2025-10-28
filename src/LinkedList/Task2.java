package LinkedList;

import java.util.LinkedList;

public class Task2 {
    public static void main(String[] args) {
        LinkedList<String> messages = new LinkedList<>();
        messages.add("Salam");
        messages.add("Necesen ?");
        messages.add("Gunun nece kecdi");
        messages.add("Helelik");
        System.out.println("Butun mesajlar:"+ messages);
        messages.removeLast();
        System.out.println("Undo emeliyyatindan sonra mesajlar:"+ messages);
    }
}

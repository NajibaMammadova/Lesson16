package LinkedList;

import java.util.LinkedList;

public class Task1 {
    public static void main(String[] args) {
        LinkedList<String> novbe = new LinkedList();
        novbe.add("Nermin");
        novbe.add("Rauf");
        novbe.add("Elvin");
        novbe.add("Sevinc");
        novbe.add("Murad");
        System.out.println("Ilkin novbe:"+novbe);
        novbe.addFirst("VIP : Kamran");
        novbe.removeLast();
        System.out.println("Yenilenmis novbe:"+novbe);
    }
}

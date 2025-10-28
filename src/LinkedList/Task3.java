package LinkedList;

import java.util.LinkedList;

public class Task3 {
    public static void main(String[] args) {
        LinkedList<String> marsurut = new LinkedList<>();
        marsurut.add("Baki");
        marsurut.add("Gence");
        marsurut.add("Quba");
        marsurut.add("Lerik");
        System.out.println("Ilkin marsurut:"+ marsurut);
        marsurut.add(2,"Qebele");
        marsurut.remove("Gence");
        System.out.println("Yenilenmis marsurut:"+ marsurut);
        System.out.println("Marsurut sayi:"+ marsurut.size());
    }
}

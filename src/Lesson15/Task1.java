package Lesson15;
import java.util.HashMap;
import java.util.Map;

public class Task1 {
    public static void main(String[] args) {
        HashMap<String,Integer> grades = new HashMap<>();
        grades.put("Orxan",95);
        grades.put("Xeyale",85);
        grades.put("Murad",78);
        System.out.println("Telebelerin qiymet siyahisi:");
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}

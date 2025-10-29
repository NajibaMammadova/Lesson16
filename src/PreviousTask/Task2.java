package PreviousTask;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;
public class Task2 {
    public static void main(String[] args) {
try{
    FileWriter writer = new FileWriter("Hekaye.txt");
    writer.write("Bir zamanlar kicik bir kendde bir usaq yasayirdi.\n");
    writer.write("O, her gun meseye gedirdi.\n ");
    writer.write("Orada vaxt keciridi.\n");
    writer.close();
    System.out.println("Melumat 'hekaye.txt' faylina yazildi.\n");
}catch(IOException e){
    System.out.println("Yazma zamani xeta bas vedi" +e.getMessage());
}
try {
    FileReader reader=new FileReader("Hekaye.txt");
    int ch;
    System.out.println("Fayldan oxunan melumat:");
    while ((ch=reader.read()) != -1){
        System.out.print((char)ch);
    }
    reader.close();
}catch(IOException e){
    System.out.println("Oxuma zamani xeta bas verdi" +e.getMessage());
}
    }
}

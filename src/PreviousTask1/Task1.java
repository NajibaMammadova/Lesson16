package PreviousTask1;
import java.io.*;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        String fileName= "buffered_text";
        try{
            FileWriter fw = new FileWriter(fileName);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("Java proqramlasdirma dilidir.");
            bw.newLine();
            bw.write("BufferWriter melumati semereli sekilde yazir.");
            bw.close();
            System.out.println("Fayl ugurla yaradildi ve mmelumatlar yazildi.");
        }
        catch (IOException e){
            System.out.println("Yazma zamani xeta bas vedi:"+e.getMessage());
    }
        try {
            FileReader fr=new FileReader(fileName);
            BufferedReader br=new BufferedReader(fr);
            String line;
            int lineNumber=1;
            System.out.println("\n Fayldan oxunan setrler:\n");
            while ((line= br.readLine()) != null){
                System.out.println(lineNumber + "." +line);
                lineNumber ++ ;
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Oxuma zamani xeta bas vedi:"+e.getMessage());
        }
        }
}

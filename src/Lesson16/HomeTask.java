package Lesson16;

import java.util.Scanner;

public class HomeTask implements Runnable {
    private String CustomerName;
    private String drink;

    public HomeTask(String customerName, String drink) {
       this.CustomerName  = customerName;
       this.drink      = drink;
    }
    @Override
    public void run() {
        try {
            System.out.println(CustomerName + " sifaris verdi: " + drink);
            System.out.println(CustomerName + " ucun" + drink + " hazirlanir");
            int prepTime = 1000 + (int) (Math.random() * 1000);
            Thread.sleep(prepTime);
            System.out.println(CustomerName + " ucun " + drink + " hazirdi");
        }catch (InterruptedException e){
            System.out.println("Hazirlanma yarimciq qaldi:"+ CustomerName );
        }
    }
}

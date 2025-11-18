package Lessonn16;

public class CoffeShotPreparation extends Thread {
    public void run() {
        try {System.out.println("Expresso shot hazirlanmasina baslandi....");
            Thread.sleep(2000);
            System.out.println("Expresso shot hazirdir");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

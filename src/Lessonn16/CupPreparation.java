package Lessonn16;

public class CupPreparation extends Thread{
    public void run(){
        try {
            System.out.println("Fincan ve sous hazirlanmasina baslandi....");
            Thread.sleep(1000);
            System.out.println("Fincan ve sous hazirdir");
        }catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}

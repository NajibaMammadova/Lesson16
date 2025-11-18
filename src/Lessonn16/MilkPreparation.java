package Lessonn16;

public class MilkPreparation extends Thread {
    @Override
    public void run() {
        try{System.out.println(" Sud kopurdulmesine baslanildi");
            Thread.sleep(3000);
            System.out.println(" Sud kopurdulmesine bitdi");
    }catch(InterruptedException e){
        e.printStackTrace();}
    }

}

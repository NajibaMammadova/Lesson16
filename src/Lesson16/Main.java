package Lesson16;

public class Main {
    public static void main(String[] args) {
        Thread customerA=new Thread(new HomeTask("Musteri A "," Expresso"));
        Thread customerB=new Thread(new HomeTask("Musteri B"," Cappuccino"));
        Thread customerC=new Thread(new HomeTask("Musteri C"," Americano"));
        customerA.start();
        customerB.start();
        customerC.start();
    }
}

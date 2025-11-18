package Lessonn16;

public class Main {
    public static void main(String[] args) {
        MilkPreparation milkPreparation = new MilkPreparation();
        CoffeShotPreparation coffeShotPreparation = new CoffeShotPreparation();
        CupPreparation cupPreparation = new CupPreparation();
        System.out.println(" Latte hazirlanmasina baslanilir ");
        milkPreparation.start();
        coffeShotPreparation.start();
        cupPreparation.start();
    }
}

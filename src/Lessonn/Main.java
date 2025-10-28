package Lessonn;


import javax.annotation.processing.Processor;
import java.util.List;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        List<Number> paymentList = new ArrayList<>();
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.addPayment(paymentList);
        System.out.println("Odenis siyahisi:");
        for(Number payment:paymentList){
            System.out.println(payment);
        }
    }

}

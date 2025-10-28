package Lessonn;
import java.util.*;
 class PaymentProcessor {
     public void addPayment(List<? super Integer> payments){
         payments.add(10);
         payments.add(15);
         payments.add(20);
     }
}

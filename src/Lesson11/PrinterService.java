package Lesson11;

import java.util.*;

class PrinterService {
     public void printAll(List<?> items){
         for(Object item:items){
             System.out.println(item);
         }
         System.out.println("-------");
     }
}

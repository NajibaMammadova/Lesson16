package Arraylist;

import java.util.ArrayList;

public class Task4 {
    public static void main(String[] args) {
        ArrayList <Integer> weights = new ArrayList <>();
        weights.add(10);
        weights.add(5);
        weights.add(3);
        weights.add(2);
        weights.add(11);
        ArrayList <Integer> heavyWeights= new ArrayList <>();
        for(int weight:weights){
            if(weight >5){
                heavyWeights.add(weight);
            }
        }
        System.out.println("Butun avadanliqlar:"+weights);
        System.out.println("Yalniz 5 kq-dan boyuk avadanliqlar:"+heavyWeights);
    }
}

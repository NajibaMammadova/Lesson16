package Lesson;

public class Main {
    public static void main(String[] args) {
        Storage<Phone>phoneStorage=new Storage<>();
        phoneStorage.store(new Phone("Iphone  17"));
        System.out.println(phoneStorage.retrieve());
        Storage<Food>foodStorage=new Storage<>();
        foodStorage.store(new Food("Pizza"));
        System.out.println(foodStorage.retrieve());
    }
}

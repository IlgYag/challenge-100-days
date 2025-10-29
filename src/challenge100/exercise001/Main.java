package challenge100.exercise001;

public class Main {

    public static void main(String[] args) {
        printInfo("Илюха", 30, 158);
        printInfo("Ильгиз",40,500);
        printInfo("Вова",4,777);
    }

    public static void printInfo(String name, int age, int favoriteNumber) {
        System.out.printf("Привет, меня зовут %1$s, мне %2$d лет. Моё любимое число %3$d\n", name, age, favoriteNumber);
    }
}

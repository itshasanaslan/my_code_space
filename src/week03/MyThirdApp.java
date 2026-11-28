package week03;

import java.util.Scanner;

public class MyThirdApp {
    public static void main(String[] args) {
       // Scanner is a class that must be instantiated
            // -5 |-5| -> 5  |5| => 5
            int x = Math.abs(12);
            double y = Math.abs(-12.0);
            //System.out.println(x);
            double base = 2;
            double power = 10;

            double result = Math.pow(base, power);
            int s = (int)Math.sqrt(25);
           // System.out.println(s);

            // 0-10
            // 1-6 inclusively. 
            int min = 1;
            int max = 6;
            int range = (max - min +1);
            int randomValue = (int) (Math.random() * range) + min;
            // 0.999 * 10 = 9
          

            System.out.println(randomValue);
    }

    public static void dontLoseThisCode() {
        String name = "mete";
        welcomeUser(name);
        System.out.println(name);
        int x = 10;
        x = triplesNumber(x);
        System.out.println("The value of x is: " + x);
    }

    public static void welcomeUser(String name) {
        System.out.println("Hello " + name);
        name = "azra";
        System.out.println("The name in the method is " + name);
    }

    public static int triplesNumber(int num) {
        num = num * 3; //
        System.out.println("The value of x in the method is " + num);
        return num;
    }

}

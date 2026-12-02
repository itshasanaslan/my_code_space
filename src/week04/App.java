package week04;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.print("What's your fullname: ");
        // STRINGS ARE IMMUTABLE
        // index starts from 0 on computers. Because index is an offset.
        String fullname = s.nextLine();

        int lengthOfName = fullname.length();

        System.out.println("There are " + lengthOfName + " letters in " + fullname);

        // find the index of Space. Take anything on the left side.
        int indexOfSpace = fullname.indexOf(" ");
        String firstName = fullname.substring(0, indexOfSpace);

        firstName = firstName.substring(0, 1).toUpperCase() + fullname.substring(1, indexOfSpace);
        String lastName = fullname.substring(indexOfSpace + 1);
        System.out.println(firstName);
        System.out.println(lastName);


        String nameOne = new String("mete");
        String nameTwo = new String("mete");

        // == sign only checks the stack part of the memory and compares address values; not the actual values. That's why the statement below is false.
        //boolean areTheyTheSame = nameOne == nameTwo;


        boolean areTheyTheSame = nameTwo.equals(nameOne);
        System.out.println("Are the names " + nameOne + " and " + nameTwo + " the same: " + areTheyTheSame);

        String fruitOne = "apple";
        String fruitTwo = "banana";

        int order = fruitTwo.compareTo(fruitOne);
        System.out.println("The character difference is " + order);

    }

    public static void dontLoseee() {
        // int r = generateANumberInRange();

        int x = 10;
        int tripled = tripleThis(x);
        System.out.println(tripleThis(15));
        System.out.println(tripleThis(30));
        System.out.println(tripleThis(-90));
    }

    public static int generateANumberInRange() {
        Scanner reader = new Scanner(System.in);
        System.out.print("Enter the min value: ");
        // LOCAL VARIABLES
        int min = reader.nextInt();
        System.out.print("Enter the max value: ");
        int max = reader.nextInt();
        int range = (max - min + 1);
        int randomValue = (int) (Math.random() * range) + min;
        return randomValue;
    }

    // that return 3 times of any number
    // parameters--arguments
    public static int tripleThis(int aNumber) {
        aNumber = aNumber * 3;
        return aNumber;
    }

}

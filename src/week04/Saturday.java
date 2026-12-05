package week04;

import java.util.Scanner;

public class Saturday {
    public static void main(String[] args) {

        double score = 85.23;
        // 90> A
        // 80> B
        // 70> C
        // 60> D
        // 50 > F
        // 50< Whaattt
        String letter;

        if (score >= 90) {
            letter = "A";
        } else if (score >= 80) {
            letter = "B";
        } else if (score >= 70) {
            letter = "C";
        } else if (score >= 60) {
            letter = "D";
        } else if (score >= 50) {
            letter = "F";
        } else {
            letter = "Dude, you need to work harder.";
        }
                System.out.println("Your letter is " + letter);

        System.out.println("Program finished.");
    }

    public static void ticketProgram() {
        // An organization is giving away free tickets for a concert to celebrate
        // women's day.
        // you must be older than or equal to 18 years and smaller than or equal 30
        // years old.
        // If you are not an adult, having a parent in present would also be enough.
        // You must be from Türkiye.

        // Relational operator
        // == are equal?
        // > greater
        // < smaller
        // >= greater or equal to
        // <= smaller or equal to
        // Create an object type of Scanner so I can read data from the user.
        Scanner reader = new Scanner(System.in);

        System.out.print("What is your gender: ");
        boolean isWoman = reader.nextLine().equals("female");

        System.out.print("Do you have a parent: ");
        boolean hasParentInPresence = reader.nextLine().equals("yes");

        System.out.print("Which country are u from: ");
        String country = reader.nextLine();
        boolean isFromAnotherCountry = !country.equals("turkiye");

        System.out.print("How old are you: ");

        int age = reader.nextInt();

        // binary AND operator. &&
        // binary OR operator ||
        // unary NOT operator !
        boolean isAgeEligible = age >= 18 && age <= 30;

        boolean canClaimTicket = (!isFromAnotherCountry && isWoman) && (isAgeEligible || hasParentInPresence);
        System.out.println("Is the user over 18: " + isAgeEligible);
        System.out.println("Is the user a woman: " + isWoman);
        System.out.println("Country name: " + country);
        System.out.println("Has a parent in present: " + hasParentInPresence);
        System.out.println("Is From another country: " + isFromAnotherCountry);
        System.out.println("Can user claim a ticket: " + canClaimTicket);

        // the user can claim a ticket.

        // if user can claim: print You can get a ticket.
        if (canClaimTicket) {
            // any variable that is created between two curly brackets are called
            // LOCAL VARIABLE. They cannot be accessed from outside.
            System.out.println("I'm happy for you. You can get a ticket. Now we will create an account for you!");
            /**
             * username
             * password
             * we will give the ticket
             * we will generate a ticket name
             */

        } else {
            System.out.println("I'm sorry for you. Maybe in another life");
        }

        // otherwise: I'm sorry for you. Maybe in another life.

    }
}

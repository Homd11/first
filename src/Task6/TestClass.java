package Task6;

import java.util.Scanner;

public class TestClass {

    public static void main(String[] args) {
        AgeValidator validator = new AgeValidator();
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter age for voting check: ");
            int votingAge = scanner.nextInt();
            validator.checkVotingAge(votingAge);
        } catch (InvalidAgeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Voting age check completed");
        }

        System.out.println();

        try {
            System.out.print("Enter age for driving check: ");
            int drivingAge = scanner.nextInt();
            validator.checkDrivingAge(drivingAge);
        } catch (InvalidAgeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Driving age check completed");
        }

        System.out.println();

        try {
            System.out.print("Enter age for retirement check: ");
            int retirementAge = scanner.nextInt();
            validator.checkRetirementAge(retirementAge);
        } catch (InvalidAgeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Retirement age check completed");
        }
    }
}

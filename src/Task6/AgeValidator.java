package Task6;

class AgeValidator {

    public void checkVotingAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or older to vote");
        }
        System.out.println("Valid voting age: " +18+ " or older, provided age: " + age);
    }

    public void checkDrivingAge(int age) throws InvalidAgeException {
        if (age < 16) {
            throw new InvalidAgeException("Age must be 16 or older to drive");
        }
        System.out.println("Valid driving age: " + 16 + " or older, provided age: " + age);
    }

    public void checkRetirementAge(int age) throws InvalidAgeException {
        if (age < 60) {
            throw new InvalidAgeException("Age must be 60 or older to retire");
        }
        System.out.println("Valid retirement age: " + 60+ " or older, provided age: " + age);
    }
}


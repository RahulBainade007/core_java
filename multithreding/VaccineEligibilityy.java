package multithreding;


public class VaccineEligibilityy {
    private int age;
    private boolean hasHealthCondition;

    public VaccineEligibilityy(int age, boolean hasHealthCondition) {
        this.age = age;
        this.hasHealthCondition = hasHealthCondition;
    }

    public boolean isEligible() 
    {
        return age >= 18 && (age < 60 || hasHealthCondition);
    }
}

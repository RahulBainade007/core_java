package multithreding;

public class Userr {
    private String name;
    private VaccineEligibilityy eligibility;
    private DoseBookingg doseBooking;

    public Userr(String name, int age, boolean hasHealthCondition) {
        this.name = name;
        this.eligibility = new VaccineEligibilityy(age, hasHealthCondition);
        this.doseBooking = new DoseBookingg();
    }

    public boolean isEligible() {
        return eligibility.isEligible();
    }

    public void bookDose() {
        if (!isEligible()) {
            throw new RuntimeException("You are not eligible for the vaccine.");
        }

        doseBooking.bookDose();
        System.out.println("Dose booked successfully for " + name);
    }

    public boolean isDoseBooked() {
        return doseBooking.isDoseBooked();
    }
}

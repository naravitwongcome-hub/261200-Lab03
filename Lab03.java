//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// 680610761 Naravit Wongcome

public class Lab03 {
        public static void main(String[] args) {
                int currentYear = 2026;

                // Test custom patient with invalid height (falls back to 160.0)
                Patient game = new Patient(1, "i game", 2007, 3000, 200);
                System.out.println(game.getHeight());
                System.out.println(game.getDetails(currentYear));
                System.out.println();

                // Test valid patient (5-arg constructor chaining)
                Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
                System.out.println(validPt.getDetails(currentYear));
                System.out.println();

                // Test invalid height and weight (fall back to defaults)
                Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
                System.out.println(invalidPt.getDetails(currentYear));
                System.out.println();

                // Test invalid currentYear (returns age -1)
                System.out.println(validPt.getDetails(1026));
                System.out.println();

                // Test full 7-arg constructor, new getters, and getBMI()
                Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
                System.out.println("Blood Group: " + patient.getBloodGroup());
                System.out.println("Phone Number: " + patient.getPhoneNumber());
                System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
                System.out.println();

                // Test default constructor
                Patient defaultPt = new Patient();
                System.out.println(defaultPt.getDetails(currentYear));
                System.out.println();

                // Test invalid blood group and phone number (fall back to Unknown)
                Patient invalidExtraPt = new Patient(1003, "Test User", 2005, 170.0, 65.0, "Z", "abc");
                System.out.println(invalidExtraPt.getDetails(currentYear));
        }
}

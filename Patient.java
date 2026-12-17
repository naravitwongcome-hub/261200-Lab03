// 680610761 Naravit Wongcome

public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private String phoneNumber;

    // Default constructor chaining to the 5-argument constructor
    public Patient() {
        this(999, "Unknown", 2026, 160.0, 60.0);
    }

    // 5-argument constructor chaining to the full 7-argument constructor
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // Full constructor: invalid inputs fall back to default values
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        if (id > 0) {
            this.id = id;
        } else {
            this.id = 999; // default ID for invalid input
        }

        if (validateNameLength(name)) {
            this.name = name.trim();
        } else {
            this.name = "Unknown"; // default name if null, empty, or over 30 characters
        }

        if (birthYear >= 1900 && birthYear <= 2026) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = 2000; // default birth year if outside 1900-2026
        }

        if (height >= 30.0 && height <= 300.0) {
            this.height = height; // valid height range: 30-300 cm
        } else {
            this.height = 160.0; // default average Thai height (cm)
        }

        if (weight >= 0.5 && weight <= 500.0) {
            this.weight = weight; // valid weight range: 0.5-500 kg
        } else {
            this.weight = 60.0; // default average Thai weight (kg)
        }

        if (validateBloodGroup(bloodGroup)) {
            this.bloodGroup = bloodGroup.trim().toUpperCase();
        } else {
            this.bloodGroup = "Unknown"; // default for invalid blood group
        }

        if (validatePhoneNumber(phoneNumber)) {
            this.phoneNumber = phoneNumber.trim();
        } else {
            this.phoneNumber = "Unknown"; // default for invalid phone number
        }
    }

    private boolean validateNameLength(String name) {
        if (name == null) {
            return false;
        }
        String trimmed = name.trim();
        return !trimmed.isEmpty() && trimmed.length() <= 30;
    }

    private boolean validateBloodGroup(String bloodGroup) {
        if (bloodGroup == null) {
            return false;
        }
        String bg = bloodGroup.trim().toUpperCase();
        return bg.equals("A") || bg.equals("B") || bg.equals("AB") || bg.equals("O")
                || bg.equals("A+") || bg.equals("A-")
                || bg.equals("B+") || bg.equals("B-")
                || bg.equals("AB+") || bg.equals("AB-")
                || bg.equals("O+") || bg.equals("O-");
    }

    private boolean validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null) {
            return false;
        }
        String trimmed = phoneNumber.trim();
        if (trimmed.length() > 20) {
            return false;
        }
        int digitCount = 0;
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (Character.isDigit(c)) {
                digitCount++;
            } else if (c != '-' && c != '+' && c != ' ') {
                return false;
            }
        }
        return digitCount >= 7 && digitCount <= 15;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    // Returns -1 if currentYear is earlier than birthYear
    public int getAge(int currentYear) {
        if (currentYear < this.birthYear) {
            return -1;
        }
        return currentYear - this.birthYear;
    }

    // BMI = weight (kg) / (height (m))^2
    public double getBMI() {
        if (this.height <= 0) {
            return 0.0;
        }
        double heightInMeters = this.height / 100.0;
        return this.weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber + "\n" +
                "Patient BMI: " + String.format("%.2f", getBMI());
    }
}

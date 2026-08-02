package utils;

public class InputValidator {

    public static boolean isValidName(String name) {
        return name.matches("[A-Za-z ]{2,30}");
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }

    public static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public static boolean isValidGender(String gender) {

        return gender.equalsIgnoreCase("Male")
                || gender.equalsIgnoreCase("Female")
                || gender.equalsIgnoreCase("Other");
    }

    public static boolean isValidDOB(String dob) {

        return dob.matches("\\d{4}-\\d{2}-\\d{2}");
    }

}
package com.pluralsight;

public class NameFormatter {

    // Private constructor so the class cannot be instantiated
    private NameFormatter() {}

    // Format with first and last name only
    public static String format(String firstName, String lastName) {
        return lastName + ", " + firstName;
    }

    // Format with all components
    public static String format(String prefix, String firstName, String middleName,
                                String lastName, String suffix) {
        StringBuilder formatted = new StringBuilder();

        // LastName always required
        formatted.append(lastName);

        // Add comma then prefix + first + middle
        formatted.append(", ");

        if (prefix != null && !prefix.isEmpty()) {
            formatted.append(prefix).append(" ");
        }

        if (firstName != null && !firstName.isEmpty()) {
            formatted.append(firstName).append(" ");
        }

        if (middleName != null && !middleName.isEmpty()) {
            formatted.append(middleName).append(" ");
        }

        // Trim to remove any trailing space
        String result = formatted.toString().trim();

        // Add suffix if exists
        if (suffix != null && !suffix.isEmpty()) {
            result += ", " + suffix;
        }

        return result;
    }

    // Format when given a fullName in “Prefix First Middle Last, Suffix” form
    public static String format(String fullName) {
        // Split suffix if comma present
        String suffix = "";
        String[] parts = fullName.split(",");
        if (parts.length > 1) {
            suffix = parts[1].trim();
        }

        // Split the main part by spaces
        String[] nameParts = parts[0].trim().split(" ");
        String prefix = "", first = "", middle = "", last = "";

        if (nameParts.length == 4) {
            prefix = nameParts[0];
            first = nameParts[1];
            middle = nameParts[2];
            last = nameParts[3];
        } else if (nameParts.length == 3) {
            first = nameParts[0];
            middle = nameParts[1];
            last = nameParts[2];
        } else if (nameParts.length == 2) {
            first = nameParts[0];
            last = nameParts[1];
        }

        return format(prefix, first, middle, last, suffix);
    }
}

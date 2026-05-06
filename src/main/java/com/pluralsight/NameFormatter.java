package com.pluralsight;

public class NameFormatter {
    private String firstName;
    private String middleName;
    private String lastName;
    private String prefix;
    private String suffix;
    private NameFormatter(String firstName, String middleName, String lastName, String prefix, String suffix) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.prefix = prefix;
        this.suffix = suffix;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPrefix() {
        return prefix;
    }

    public String getSuffix() {
        return suffix;
    }


    public static String format(String firstName, String lastName) {

    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix) {

    }
}

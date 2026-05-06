package com.pluralsight;

import java.util.Arrays;

public class NameFormatter {
    private  static String firstName;
    private  String middleName;
    private  String lastName;
    private  String prefix;
    private  String suffix;
    private NameFormatter() {
    }

    public static String format(String firstName, String lastName) {
        return firstName + " " + lastName;
    }

    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix) {
        return prefix + " " + firstName + " " + middleName + " " + lastName + ", " + suffix;
    }

    public static String format(String fullName) {
        String prefix = "";
        String suffix = "";
        String middleName = "";
        int index = 0;
        String[] splitName = fullName.trim().split(" ");

        //prefix
        if(splitName[index].contains(".")) {
            prefix = splitName[index];

            index++;
        }

        String firstName = splitName[index];
        index++;

        if (splitName.length - index  > 2) {
            middleName = splitName[index];
            index++;
        }

        String lastName = splitName[index];
        index++;

        //suffix
        if(index < splitName.length) {
            suffix = splitName[index];

        }


        return prefix + " " + firstName + " " + middleName + " " + lastName + ", " + suffix;
    }
}

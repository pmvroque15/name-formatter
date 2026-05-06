package com.pluralsight;


import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String fullName = NameFormatter.format(
                        "Mel B Johnson, PhD");

        System.out.println(fullName);

    }
}
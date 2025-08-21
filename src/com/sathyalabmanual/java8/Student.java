package com.sathyalabmanual.java8;

import java.util.Map;

public class Student {
    public static void main(String[] args) {
        Map<String, Double> studentData = Map.of(
            "Ratan", 87.5,
            "Sathya", 34.5,
            "KB", 99.5,
            "Chandu", 77.0
        );
        studentData.forEach((s1, s2) ->
            System.out.println("Student " + s1 + " Marks " + s2)
        );
    }
}

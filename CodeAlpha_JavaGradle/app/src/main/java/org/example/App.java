package org.example;

public class App {

    public String getMessage() {
        return "CodeAlpha DevOps Internship - Java Gradle Project";
    }

    public static void main(String[] args) {

        App app = new App();

        System.out.println("=================================");
        System.out.println(app.getMessage());
        System.out.println("Build Automation Successful!");
        System.out.println("=================================");

    }
}
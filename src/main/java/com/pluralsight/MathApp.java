package com.pluralsight;

public class MathApp {

    public static void main(String[] args) {

        //variables to represent bob and garys salary
        int bobSalary = 50000;
        int garySalary = 75000;

        //store the higher salary in the highestSalary variable
        int highestSalary = Math.max(50000, 75000);
        System.out.println(highestSalary + " is the higher salary.");

        //variables to represent car and truck price
        double carPrice = 20000.0;
        double truckPrice = 100000.0;

        //store the smaller price in the lowerPrice variable
        double lowerPrice = Math.min(20000.0, 100000.0);
        System.out.println("The lower price is " + lowerPrice);

        //variables of PI and a circle radius
        double pi = 3.14;
        double radius = 7.25;

        //make a variable with the formula to find the area
        double area = pi * (radius * radius);
        System.out.println("The area is " + area);

        //make a variable of the starting number
        double number = 5.0;

        //make a variable using the square root method
        double squareRoot = Math.sqrt(number);
        System.out.println("The square root is " + squareRoot);

        //set the variables for each point
        int x1 = 5;
        int x2 = 85;
        int y1 = 10;
        int y2 = 50;

        //set a variable that uses the function for slope
        double slope = Math.sqrt(Math.pow((x2 - x1),2) + Math.pow((y2-y1), 2));
        System.out.println("The distance between both points is " + slope);

        //set the existing number variable to -3.8
        number = -3.8;

        //make a variable using the abs method
        double absValue = Math.abs(number);
        System.out.println("The absolute value is " + absValue);

        //create a random number using the random method
        double ranNumber = Math.random();
        System.out.println("Random number: " + ranNumber);

        //create a variable for the conversions of days to hours and hours to minutes
        int days = 24;
        int dayToHours = days * 24;
        int hoursToMinutes = dayToHours * 60;
        System.out.println("There are " + hoursToMinutes + " minutes in 24 days.");

        //bonus: keep the conversion going
        int minutesToSeconds = hoursToMinutes * 60;
        int secondsToMilliseconds = minutesToSeconds * 1000;
        System.out.println("There are " + secondsToMilliseconds + " milliseconds in 24 days.");
    }

}

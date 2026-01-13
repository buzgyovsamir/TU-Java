package prep1;

import java.util.Scanner;

public class BMICalculator {

    public static void printIntroduction() {
        System.out.println("This program calculates your BMI (Body Mass Index).");
        System.out.println("You will be asked for your height in inches and weight in pounds.");
        System.out.println("Then the program will show your BMI and status.\n");
    }
    public static double getBMI(Scanner input){
        System.out.print("Enter your weight in pounds: ");
        double weightPounds = input.nextDouble();

        System.out.print("Enter your height in inches: ");
        double heightInches = input.nextDouble();

        return bmiFor(weightPounds, heightInches);
    }


    public static double bmiFor(double weight, double height){
        return weight*703/ (height*height);
    }

    public static String getStatus(double bmi){
        if (bmi <= 18.5){
            return "underweight";
        } else if (bmi <= 25){
            return "normal";
        }else if(bmi <= 30){
            return "overweight";
        }else return "obese";
    }

    public static void reportResults(int personNumber, double bmi, String status){
        double roundedBmi = (double) Math.round(bmi * 100) / 100;

        System.out.println("Person #" + personNumber +
                " has BMI = " + roundedBmi +
                " and is " + status + ".");
    }


    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        printIntroduction();                // казваме на потребителя какво прави програмата
        double bmi = getBMI(console);       // взимаме BMI от потребителя
        String status = getStatus(bmi);     // определяме статус
        reportResults(1, bmi, status);      // показваме резултатите

        console.close();
    }

}

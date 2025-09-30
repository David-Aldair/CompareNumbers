package com.pluralsight;

public class CompareNumbers {

    public static void main(String[] args) {

        System.out.println( isEven(5));
        System.out.println( isEven(4));

        //more verbose with variables and soring output from the function
        //int number = 6
                //boolean result = (0)
        System.out.println(isPositive(4));
    }

    public static boolean isEven(int number) {

        //if the number is even, return true
        //using the modulus(%) we can determine the remainder after
        //dividing by 2. If there is a remainder it's odd
        //if there is no remainder it's even
        if(number % 2 == 0){
            return true;
        }

        //return false if it was not even
        return false;

        //slick one line return to determine true false
        //return number % 2 == 0;



    }

    public static boolean isPositive(double number) {

        //if the number is > than 0 it's positive
        //if the number is < than 0 it's negative
        //we are calling 0 not positive
        if(number > 0){
            return true;

        }else{
            return false;
        }

        //one liner
        //return number > 0;

    }
}

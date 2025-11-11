package com.back;

public class Calc {
    public static int run(String input) {

        String[] leftValues = input.split("\\+");
        if (leftValues.length == 3){
            int a = Integer.parseInt(leftValues[0].trim());
            int b = Integer.parseInt(leftValues[1].trim());
            int c = Integer.parseInt(leftValues[2].trim());
            return a + b + c;

        }
        if(leftValues.length == 2){
            int a = Integer.parseInt(leftValues[0].trim());
            int b = Integer.parseInt(leftValues[1].trim());
            return a + b;
        }
        leftValues = input.split("-",2);
        if(leftValues.length == 2){
            int a = Integer.parseInt(leftValues[0].trim());
            int b = Integer.parseInt(leftValues[1].trim());
            return a - b;
        }

        return 0;
    }
}

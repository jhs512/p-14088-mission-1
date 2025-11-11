package com.back;

public class Calc {
    public static int run(String input) {

        String[] leftValues = input.split("\\+");
        if (input.contains("+") && input.contains("-")){
            String[] firstSplit = input.split("-",2);
            String[] plusSplit = firstSplit[1].split("\\+");
            int a = Integer.parseInt(firstSplit[0].trim());
            int b = Integer.parseInt(plusSplit[0].trim());
            int c = Integer.parseInt(plusSplit[1].trim());

            return a-b+c;
        }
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

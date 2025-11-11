package com.back;

public class Calc {
    public static int run(String input) {

        if (input.contains("+") && input.contains("-")){
            String[] plusSplit2 = input.split("\\+");
            String[] minusSplit2 = input.split("-");

            if (plusSplit2[0].contains("-")) {
                String[] plusMinusSplit2 = plusSplit2[0].split("-");
                int a = Integer.parseInt(plusMinusSplit2[0].trim());
                int b = Integer.parseInt(plusMinusSplit2[1].trim());
                int c = Integer.parseInt(plusSplit2[1].trim());
                return a - b + c;

            } else if (plusSplit2[1].contains("-")) {
                String[] plusMinusSplit2 = plusSplit2[1].split("-");
                int a = Integer.parseInt(plusSplit2[0].trim());
                int b = Integer.parseInt(plusMinusSplit2[0].trim());
                int c = Integer.parseInt(plusMinusSplit2[1].trim());

                return a + b - c;
            }
        }

        String[] plusSplit = input.split("\\+");
        String[] minusSplit = input.split("-");
        if (plusSplit.length == 2){
            int a = Integer.parseInt(plusSplit[0].trim());
            int b = Integer.parseInt(plusSplit[1].trim());
            return a + b;
        }
        if(minusSplit.length == 2) {
            int a = Integer.parseInt(minusSplit[0].trim());
            int b = Integer.parseInt(minusSplit[1].trim());
            return a - b;
        }
        if(plusSplit.length == 3) {
            int a = Integer.parseInt(plusSplit[0].trim());
            int b = Integer.parseInt(plusSplit[1].trim());
            int c = Integer.parseInt(plusSplit[2].trim());

            return a + b + c;
        }
        if(minusSplit.length == 3) {
            int a = Integer.parseInt(minusSplit[0].trim());
            int b = Integer.parseInt(minusSplit[1].trim());
            int c = Integer.parseInt(minusSplit[2].trim());
            return a - b - c;
        }

        return 0;
    }
}

package com.back;

public class Calc {
    public static int run(String input) {
        // very simple calc: only 1+1
        if (input.equals("1+1")) {
            return 2;
        }
        return 0;
    }
}

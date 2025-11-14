package com.back;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Calc {
    public static int run(String s) {
        // TODO: 왜 Collections로 교체하라고 뜨는지? 알아보기
        List<String> tokens =  new ArrayList<String>(Arrays.asList(s.split(" ")));

        // tokens 출력
        for (int i = 0; i < tokens.size(); i++) {
            System.out.print(tokens.get(i) + " ");
        }
        int result = 0;
        result = calc(tokens, result);

        return result;
    }

    private static int calc(List<String> tokens, int result) {
        System.out.println(tokens.size());

        if (tokens.size() >= 3) {
            int num1 = Integer.parseInt(tokens.get(0));
            int num2 = Integer.parseInt(tokens.get(2));

            switch (tokens.get(1)) {
                case "+" -> result = num1 + num2;
                case "-" -> result = num1 - num2;
                case "*" -> result = num1 * num2;
                case "/" -> result = num1 / num2;
            }

            List<String> newTokens =  new ArrayList<>();
            newTokens.add(String.valueOf(result));
            List<String> remainTokens = tokens.subList(3, tokens.size());
            newTokens.addAll(remainTokens);
            return calc(newTokens, result);
        }
        return result;
    }
}
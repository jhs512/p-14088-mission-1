package com.back;

public class Calc {

    public static int run(String input) {
        // 공백 제거, 토큰 분리
        String[] tokens = input.trim().split("\\s+");

        int result = parseNumber(tokens[0]);

        for (int i = 1; i < tokens.length; i += 2) {
            String operator = tokens[i];
            int nextNumber = parseNumber(tokens[i + 1]);
            result = applyOperation(result, nextNumber, operator);
        }

        return result;
    }

    // 문자열을 숫자로 변환
    private static int parseNumber(String str) {
        return Integer.parseInt(str);
    }

    //연산 수행
    private static int applyOperation(int left, int right, String op) {
        return switch (op) {
            case "+" -> left + right;
            case "-" -> left - right;
            default -> left * right;
        };
    }
}

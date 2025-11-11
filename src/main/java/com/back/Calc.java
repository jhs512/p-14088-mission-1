package com.back;

import java.util.ArrayList;
import java.util.List;

public class Calc {
    public static int run(String cmd) {
        String[] bits = cmd.trim().split(" ");
        List<String> tokens = new ArrayList<>();
        for (String b : bits) {
            tokens.add(b);
        }

        //곱셈 우선 계산
        for(int i = 0; i < tokens.size(); i++){   //*가 i번째니까 i-1, i, i+1을 하나의 값으로
            if(tokens.get(i).equals("*")){
                int mul = Integer.parseInt(tokens.get(i-1)) * Integer.parseInt(tokens.get(i+1));
                tokens.set(i-1, String.valueOf(mul));
                tokens.remove(i);
                tokens.remove(i);
                i--;
            }
        }

        int result = Integer.parseInt(tokens.get(0));

        for (int i = 1; i < tokens.size(); i+= 2) {
            String op = tokens.get(i);
            int n =  Integer.parseInt(tokens.get(i+1));
            if(op.equals("+")) result += n;
            if(op.equals("-")) result -= n;
        }
        return result;
    }

}

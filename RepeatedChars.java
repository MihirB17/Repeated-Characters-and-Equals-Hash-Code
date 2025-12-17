package com.fullstack.controller;

import java.util.Arrays;

public class RepeatedChars {

    static void main() {
        String input = "Programming";

        char str[] = input.toLowerCase().toCharArray();

        Arrays.sort(str);

        for (int i = 0; i < str.length; i++) {

            int count = 1;

            char temp = str[i];

            for (int j = i + 1; j < str.length; j++) {
                if (str[i] == str[j]) {
                    i++;
                    count++;
                }
            }

            if (count > 1) {
                IO.println(temp + ": " + count);
            }
        }
    }
}

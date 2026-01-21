package com.example.advent;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class DayOne {

    public static void main(String[] args) {
        String filePath = "C:\\Users\\jesse\\Desktop\\code.txt";
        try (FileInputStream fis = new FileInputStream(filePath);
             InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(isr)) {
            String line;
            while ((line = br.readLine()) != null) {
                parse(line);
            }
            System.out.println(numZeroes);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static int currentLocation = 50, numZeroes = 0;
    public static void parse(String line) {
        char direction = line.charAt(0);
        int value = Integer.parseInt(line.substring(1));
        int sign = direction == 'L' ? -1 : 1;
        currentLocation += sign * value;
        if (currentLocation % 100 == 0) {
            numZeroes++;
        }
    }
}

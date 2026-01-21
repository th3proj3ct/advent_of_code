package com.example.advent;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class DayOnePt2 {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\jesse\\Desktop\\code.txt";
        try (FileInputStream fis = new FileInputStream(filePath);
             InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(isr)) {
            String line;
            while ((line = br.readLine()) != null) {
                parse(line);
            }
            System.out.println(count);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static int position = 50, count = 0;

    public static void parse(String line) {
        char dir = line.charAt(0);
        int steps = Integer.parseInt(line.substring(1));

        int fullCycles = steps / 100;
        int remainder = steps % 100;

        count += fullCycles;

        int start = position;
        int end;
        if (dir == 'R') {
            end = (start + remainder)%100; //if >=100, truncate down
            // did we wrap past 0?
            if (start !=0 && end != 0 && end < start && remainder > 0) {
                count++;
            }
        } else { // 'L'
            end = (start - remainder);
            if(end<0){ //Bring back to positive value
                end = 100+end;
            }
            // did we wrap past 0?
            if (start !=0 && end != 0 && end > start && remainder > 0) {
                count++;
            }
        }
        // landed on zero
        if (end == 0) {
            count++;
        }
        position = end;
    }
}

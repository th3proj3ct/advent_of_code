package com.example.advent;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;

public class DayThree {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\jesse\\Desktop\\code.txt";
        try (FileInputStream fis = new FileInputStream(filePath);
             InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(isr)) {
            String line;
            while ((line = br.readLine()) != null) {
                parsePartTwo(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println(sum);
        System.out.println(bigSum);
    }

    static int sum = 0;
    static BigInteger bigSum=BigInteger.ZERO;
    public static void parsePartTwo(String line){
        System.out.println("---- on "+line);
        if(line.startsWith("23")){
            System.out.println("s");
        }
        //get the highest character excluding the last
        String characters="";
        int maxCharIndex = 0;
        for(int length=11; length>=0; length--) {
            char maxChar = 0;
            for (int i = maxCharIndex; i < (line.length() - length); i++) {
                char d = line.charAt(i);
                if (line.charAt(i) > maxChar) {
                    maxChar = line.charAt(i);
                    maxCharIndex = i+1;
                }
            }
            characters+=maxChar;
        }
//        System.out.println("Highest char = " + maxChar + " at index " + maxCharIndex);
        char maxChar2 = 0;
        for (int i = maxCharIndex + 1; i < line.length(); i++) {
            if (line.charAt(i) > maxChar2) {
                char d = line.charAt(i);
                maxChar2 = line.charAt(i);
            }
        }
//        String s = maxChar + "" + maxChar2;
        System.out.println("final char = " + characters);
        bigSum=bigSum.add(new BigInteger(characters));
//        sum+=Integer.parseInt(s);
    }

    public static void parsePartOne(String line) {
        System.out.println("----");
        //get the highest character excluding the last
        char maxChar = 0;
        int maxCharIndex = 0;
        for (int i = 0; i < line.length() - 1; i++) {
            if (line.charAt(i) > maxChar) {
                maxChar = line.charAt(i);
                maxCharIndex = i;
            }
        }
        System.out.println("Highest char = " + maxChar + " at index " + maxCharIndex);
        char maxChar2 = 0;
        for (int i = maxCharIndex + 1; i < line.length(); i++) {
            if (line.charAt(i) > maxChar2) {
                char d = line.charAt(i);
                maxChar2 = line.charAt(i);
            }
        }
        String s = maxChar + "" + maxChar2;
        System.out.println("final char = " + s);
        sum+=Integer.parseInt(s);
    }

}

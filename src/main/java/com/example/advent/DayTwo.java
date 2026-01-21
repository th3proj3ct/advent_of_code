package com.example.advent;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

public class DayTwo {
    public static void main(String[] args) {
        String s = "21212121";
        String ss = s.substring(0, 1);
        String filePath = "C:\\Users\\jesse\\Desktop\\code.txt";
        try (FileInputStream fis = new FileInputStream(filePath);
             InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(isr)) {
            String line;
            while ((line = br.readLine()) != null) {
                parse(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void parse(String line) {
        String[] ranges = line.split(",");
        for (String range : ranges) {
            String[] ids = range.split("-");
            BigInteger startId = new BigInteger(ids[0]);
            BigInteger endId = new BigInteger(ids[1]);
            checkIdsPtTwo(startId, endId);
        }
        System.out.println(sumInvalids);
    }

    static BigInteger sumInvalids = new BigInteger("0");

    public static void checkIdsPtTwo(BigInteger start, BigInteger end) {
        Set<String> alreadyCounted = new HashSet<>();

        for (BigInteger id = start; id.compareTo(end) <= 0; id = id.add(BigInteger.ONE)) {
            String idStr = id.toString();
            alreadyCounted.clear();
            //Length of substrings you want to check, starting from 1 character, to half the total string
            for (int l = 1; l < idStr.length() / 2 + 1; l++) {
                String firstSelection = idStr.substring(0, l); //Grab the first L characters to see if they repeat
                boolean isValid = true; //Valid until proven otherwise, then break
                for (int i = 1; i < idStr.length() / l + 1; i++) {
                    //Get the next L characters, looping till the end
                    String nextSelection = idStr.substring(i * l, Math.min(i * l + l, idStr.length()));
                    if (!firstSelection.equals(nextSelection) && !nextSelection.isBlank()) {
                        //If a single next set doesn't match the first, it's not a repeat, break out.
                        isValid = false;
                        break;
                    }

                }
                //If we never flagged it as being invalid, add it.  We have a set for already counted for cases like
                //222222 being hit with "2" repeating, "22" repeating, and "222" repeating, dont want to add "222222" 3 times.
                if (isValid && alreadyCounted.add(idStr)) {
                    sumInvalids = sumInvalids.add(new BigInteger(idStr));
                }
            }
        }
    }

    public static void checkIdsPtOne(BigInteger start, BigInteger end) {
        for (BigInteger id = start; id.compareTo(end) <= 0; id = id.add(new BigInteger("1"))) {
            String idStr = "" + id;
            if ((idStr).length() % 2 == 0) { //must be even for 2 repeats
                String firstHalf = idStr.substring(0, idStr.length() / 2);
                String secondHalf = idStr.substring(idStr.length() / 2);
                if (firstHalf.equals(secondHalf)) {
                    sumInvalids = sumInvalids.add(new BigInteger(idStr));
                }
            }
        }
    }
}

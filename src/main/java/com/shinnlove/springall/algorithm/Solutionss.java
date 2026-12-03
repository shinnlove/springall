/**
 * Inc.
 * Copyright (c) 2004-2024 All Rights Reserved.
 */
package com.shinnlove.springall.algorithm;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Tony Zhao
 * @version $Id: Solutionss.java, v 0.1 2024-01-29 8:17 PM Tony Zhao Exp $$
 */
public class Solutionss {

    public static void main(String[] args) {

    }

    public int longestNoDup(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        if (s.length() == 1) {
            return 1;
        }

        int currentLen = 0;
        int maxUnDupLen = 0;
        int len = s.length();

        Map<String, Integer> charPosMap = new HashMap<>();

        for (int i = 0; i < len; i++) {

            char c = s.charAt(i);
            String ce = String.valueOf(c);

            if (!charPosMap.containsKey(ce)) {

                charPosMap.put(ce, i);

                currentLen++;
                if (currentLen > maxUnDupLen) {
                    maxUnDupLen = currentLen;
                }

            } else {
                int index = charPosMap.get(ce);

                currentLen = i - index;

                charPosMap.put(ce, i);
            }

        }

        return maxUnDupLen;
    }

}
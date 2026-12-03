/**
 * Inc.
 * Copyright (c) 2004-2024 All Rights Reserved.
 */
package com.shinnlove.springall.algorithm;

import java.util.Objects;

/**
 * @author Tony Zhao
 * @version $Id: FindTheDifference.java, v 0.1 2024-01-17 11:43 AM Tony Zhao Exp $$
 */
public class FindTheDifference {

    public char findTheDifference(String s, String t) {

        if (Objects.isNull(t) || "".equals(t)) {
            return s.charAt(0);
        }

        int[] arr = new int[26];
        for (int i = 0; i < t.length(); i++) {
            int index = t.charAt(i) - 'a';
            arr[index]++;
        }

        for (int j = 0; j < s.length(); j++) {
            int index = s.charAt(j) - 'a';
            arr[index]--;
        }

        for (int k = 0; k < 26; k++) {
            if (arr[k] > 0) {
                return (char) (k + 97);
            }
        }

        return 'a';
    }

}
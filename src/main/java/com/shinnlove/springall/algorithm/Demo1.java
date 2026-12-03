/**
 * Inc.
 * Copyright (c) 2004-2024 All Rights Reserved.
 */
package com.shinnlove.springall.algorithm;

import java.util.Scanner;

/**
 * @author Tony Zhao
 * @version $Id: Demo1.java, v 0.1 2024-04-02 10:56 AM Tony Zhao Exp $$
 */
public class Demo1 {

    // 本题为考试多行输入输出规范示例，无需提交，不计分。

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = 0, x;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                x = sc.nextInt();
                ans += x;
            }
        }
        System.out.println(ans);
    }

}
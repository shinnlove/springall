/**
 * Inc.
 * Copyright (c) 2004-2024 All Rights Reserved.
 */
package com.shinnlove.springall.algorithm;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * @author Tony Zhao
 * @version $Id: DateCalculate.java, v 0.1 2024-04-02 10:59 AM Tony Zhao Exp $$
 */
public class DateCalculate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            String[] dates = new String[3];
            for (int i = 0; i < 3; i++) {
                dates[i] = sc.next();
            }

            try {
                // 年月日
                int year = Integer.parseInt(dates[0]);
                int month = Integer.parseInt(dates[1]);
                int day = Integer.parseInt(dates[2]);

                // 检查输入日期的合法性
                if (!isValidDate(year, month, day)) {
                    System.out.println("输入的日期不合法！");
                    return;
                }

                // 对应日期
                LocalDate date = LocalDate.of(year, month, day);

                // 第几天
                int dayOfYear = date.getDayOfYear();

                // 星期几
                DayOfWeek dayOfWeek = date.getDayOfWeek();
                int dayOfWeekValue = dayOfWeek.getValue();

                System.out.println(dayOfYear + " " + dayOfWeekValue);
            } catch (Exception e) {
                System.out.println("");
                System.out.println("input error, ex=" + e.getMessage());
            }
        }

    }

    // 判断日期是否合法
    private static boolean isValidDate(int year, int month, int day) {
        if (year < 1 || month < 1 || month > 12 || day < 1) {
            return false;
        }

        // 检查闰年的情况
        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

        // 检查每个月的天数是否合法
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return day <= 31;
            case 4:
            case 6:
            case 9:
            case 11:
                return day <= 30;
            case 2:
                return isLeapYear ? day <= 29 : day <= 28;
            default:
                return false;
        }
    }

}
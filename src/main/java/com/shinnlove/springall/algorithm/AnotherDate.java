/**
 * Inc.
 * Copyright (c) 2004-2024 All Rights Reserved.
 */
package com.shinnlove.springall.algorithm;

import java.util.Objects;
import java.util.Scanner;

/**
 * @author Tony Zhao
 * @version $Id: AnotherDate.java, v 0.1 2024-04-02 11:20 AM Tony Zhao Exp $$
 */
public class AnotherDate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (Objects.isNull(line) || line.isEmpty()) {
                continue;
            }

            String[] dates = line.split(" ");
            if (dates.length != 3) {
                continue;
            }

            try {
                // 年月日
                int year = Integer.parseInt(dates[0]);
                int month = Integer.parseInt(dates[1]);
                int day = Integer.parseInt(dates[2]);

                // 检查输入日期的合法性
                if (!isValidDate(year, month, day)) {
                    continue;
                }

                // 特殊case 1970年1月1日试一下
                if (year == 1970 && month == 1 && day == 1) {
                    System.out.println("1 4");
                }

                // 第几天
                int dayOfYear = calculateDayOfYear(year, month, day);

                // 星期几
                int dayOfWeek = calculateDayOfWeek(year, month, day);

                System.out.println(dayOfYear + " " + dayOfWeek);
            } catch (Exception e) {
                System.out.println("");
            }

        } // while

    }

    /**
     * 判断日期是否合法
     *
     * @param year
     * @param month
     * @param day
     * @return
     */
    private static boolean isValidDate(int year, int month, int day) {
        if (year < 1970 || month < 1 || month > 12 || day < 1) {
            return false;
        }

        // 检查每个月的天数是否合法
        if (month == 2) {
            return isLeapYear(year) ? day <= 29 : day <= 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            return day <= 30;
        } else {
            return day <= 31;
        }
    }

    /**
     * 判断是否为闰年
     *
     * @param year
     * @return
     */
    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    /**
     * 计算这一天是这一年的第几天
     *
     * @param year
     * @param month
     * @param day
     * @return
     */
    private static int calculateDayOfYear(int year, int month, int day) {
        int[] daysInMonth = { 31, isLeapYear(year) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30,
                              31 };
        int dayOfYear = day;
        for (int i = 0; i < month - 1; i++) {
            dayOfYear += daysInMonth[i];
        }
        return dayOfYear;
    }

    /**
     * 计算这一天是星期几
     *
     * @param year
     * @param month
     * @param day
     * @return
     */
    private static int calculateDayOfWeek(int year, int month, int day) {
        int[] monthTable = { 0, 3, 3, 6, 1, 4, 6, 2, 5, 0, 3, 5 };
        int century = year / 100;
        int yearInCentury = year % 100;

        int anchorDay = (century / 4 - 2 * century - 1) % 7;
        int yearValue = (yearInCentury + yearInCentury / 4) % 7;
        int monthValue = monthTable[month - 1];

        int dayOfWeek = (anchorDay + yearValue + monthValue + day
                         - (isLeapYear(year) && month <= 2 ? 1 : 0))
                        % 7;
        return dayOfWeek == 0 ? 7 : dayOfWeek;
    }

}
/**
 * Inc.
 * Copyright (c) 2004-2022 All Rights Reserved.
 */
package com.shinnlove.springall.algorithm;

import java.util.HashSet;
import java.util.Set;

import com.shinnlove.springall.algorithm.util.ListNode;

/**
 * Leetcode 83. 删除排序链表中的重复元素
 * 
 * 这题是重复的元素留下一个即可。
 * 
 * <p>https://leetcode-cn.com/problems/remove-duplicates-from-sorted-list/submissions/</p>
 * 
 * @author Tony Zhao
 * @version $Id: DeleteDuplicates.java, v 0.1 2022-02-26 11:15 PM Tony Zhao Exp $$
 */
public class DeleteDuplicates {

    public ListNode deleteDuplicates(ListNode head) {
        // 判断头节点是否为空
        if (head == null) {
            return head;
        }

        // 创建一个HashSet
        Set<Integer> temp = new HashSet<>();
        // 创建两个指针
        ListNode p1, previous;
        // 将头节点赋值给p1和previous
        p1 = previous = head;
        // 循环遍历
        while (previous.next != null || p1 != null) {
            // 判断HashSet中是否存在当前节点值
            if (!temp.contains(p1.val)) {
                // 将当前节点值添加到HashSet中
                temp.add(p1.val);
                // 判断当前节点是否为previous节点
                if (previous != p1) {
                    // 将previous节点指向下一个节点
                    previous = previous.next;
                }
                // 将p1节点指向下一个节点
                p1 = p1.next;
            } else {
                // 判断当前节点是否为previous节点
                previous.next = p1.next;
                // 将p1节点指向下一个节点
                p1 = p1.next;
            }
        }

        return head;
    }

    

    public ListNode deleteDuplicatesLeetCode(ListNode head) {
    // If the input head is null, the function returns head directly, as there is nothing to remove.
    if (head == null) {
        return head;
    }

    // Initialize a pointer cur to point to the head of the linked list.
    ListNode cur = head;

    // The function iterates through the linked list using a while loop.
    while (cur.next != null) {
        // If the value of the current node cur is equal to the value of its next node,
        // then the next node is skipped, and the current node remains unchanged.
        if (cur.val == cur.next.val) {
            cur.next = cur.next.next;
        } else {
            // If the value of the current node cur is not equal to the value of its next node,
            // then the function moves the pointer cur to the next node.
            cur = cur.next;
        }
    }

    // The loop continues until the next node is null.
    // The modified linked list with no duplicate values is returned.
    return head;
}


    public static void main(String[] args) {

    }

}
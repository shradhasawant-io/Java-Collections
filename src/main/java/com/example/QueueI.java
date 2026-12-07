package com.example;

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueI {
    public static void main(String[] args) {
        Queue<Integer> q1 = new PriorityQueue<>();
        q1.offer(2);
        q1.offer(2);
        q1.offer(3);
        q1.offer(1);
        System.out.println(q1);
        System.out.println(q1.peek());
        System.out.println(q1.poll());
        System.out.println(q1.peek());


    }
}

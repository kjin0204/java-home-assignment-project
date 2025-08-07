package com.ohgiraffers.section03.branching;

public class A_break {
    public static void testSimpleBreakStatement() {
        for (int i = 0; i < 10; i++) {
            System.out.println("i = " + i);
            for (int j = 0; j < 10; j++) {
                System.out.println("j = " + j);
                System.out.println();
            }
        }
    }
}

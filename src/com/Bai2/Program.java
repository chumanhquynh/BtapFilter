package com.Bai2;

import java.util.List;

public class Program {
    public static void main(String[] args) {
        List<Integer> nums = List.of(5, 12, 20, 3, 11);

        int count = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) > 10) {
                count++;
                System.out.println("Cac so lon hon 10: " + nums.get(i));
            }
        }
        System.out.println("so luong phan tu lon hon 10: " + count);
    }
}

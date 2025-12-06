package com.Bai1;

import java.util.List;

public class Program {

    public static void main(String[] args) {
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6);

        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) % 2 == 0) {
                System.out.println("Danh sach so chan: ");
                System.out.println(nums.get(i));
            }
        }
    }
}

package com.Bai5;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> nums = new ArrayList<>();
        System.out.println("Nhap so luong phan tu: ");
        int n;

        while (true) {
            try {
                n = Integer.parseInt(sc.nextLine());
                break;
            }
            catch (Exception e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }

        for (int i = 0; i < n; i++) {
            while(true) {
                System.out.println("Nhap phan tu thu " + (i + 1) + ": ");
                try {
                    int number = Integer.parseInt(sc.nextLine());
                    nums.add(number);
                    break;
                }
                catch (Exception e) {
                    System.out.println("Vui long nhap so nguyen! Hay nhap lai!");
                }
            }
        }
        int max = nums.get(0);
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) > max) {
                max = nums.get(i);
            }
        }
        System.out.println("So lon nhat la: " + max);
    }
}

package com.Bai4;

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
            while (true) {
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

        int sum = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (nums.get(i) > 5) {
                sum += nums.get(i);
                System.out.println("Cac so lon hon 5: " + nums.get(i));
            }
        }
        System.out.println("Tong cac so lon hon 5: " + sum);
    }
}

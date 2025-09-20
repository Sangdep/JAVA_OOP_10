package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số hộ dân: ");
        int n234 = sc.nextInt();
        BienLai[] bienLais234 = new BienLai[n234];

        for (int i = 0; i < n234; i++) {
            System.out.println("Nhập thông tin hộ dân thứ " + (i + 1) + ":");
            bienLais234[i] = new BienLai();
            bienLais234[i].nhap234(sc);
        }

        System.out.println("\n===== DANH SÁCH BIÊN LAI =====");
        for (int i = 0; i < n234; i++) {
            System.out.println("Biên lai hộ dân thứ " + (i + 1) + ":");
            bienLais234[i].hienThi234();
        }
    }
}

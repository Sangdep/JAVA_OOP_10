package org.example;

import java.util.Scanner;

public class KhachHang {
    private String hoTen234;
    private String soNha234;
    private String maCongTo234;

    public void nhap234(Scanner sc) {
        sc.nextLine(); // bỏ qua dòng thừa
        System.out.print("Nhập họ tên chủ hộ: ");
        hoTen234 = sc.nextLine();
        System.out.print("Nhập số nhà: ");
        soNha234 = sc.nextLine();
        System.out.print("Nhập mã số công tơ: ");
        maCongTo234 = sc.nextLine();
    }

    public void hienThi234() {
        System.out.println("Họ tên chủ hộ: " + hoTen234);
        System.out.println("Số nhà: " + soNha234);
        System.out.println("Mã số công tơ: " + maCongTo234);
    }
        }

package org.example;

import java.util.Scanner;

public class BienLai {
    private KhachHang khachHang234;
    private int chiSoCu234;
    private int chiSoMoi234;

    public void nhap234(Scanner sc) {
        khachHang234 = new KhachHang();
        khachHang234.nhap234(sc);
        System.out.print("Nhập chỉ số cũ: ");
        chiSoCu234 = sc.nextInt();
        System.out.print("Nhập chỉ số mới: ");
        chiSoMoi234 = sc.nextInt();
    }

    public int tinhTien234() {
        return (chiSoMoi234 - chiSoCu234) * 750;
    }

    public void hienThi234() {
        khachHang234.hienThi234();
        System.out.println("Chỉ số cũ: " + chiSoCu234);
        System.out.println("Chỉ số mới: " + chiSoMoi234);
        System.out.println("Số tiền phải trả: " + tinhTien234());
        System.out.println("---------------------------");
    }
}

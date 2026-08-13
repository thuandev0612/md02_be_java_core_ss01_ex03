package md02_ss01_bai3;

import java.util.Scanner;

public class CurrencyExchangeCasting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("nhập tỉ giá usd to Vnd");
        double usdratte = Double.parseDouble(sc.nextLine());
        System.out.println("nhập tỉ giá ur to vnd");
        double urrate = Double.parseDouble(sc.nextLine());
        System.out.println("nhap ti gia usd");
        double usdamount = Double.parseDouble(sc.nextLine());
        System.out.println("nhap ti giá ur");
        double uramount = Double.parseDouble(sc.nextLine());
        // tính tien quy đổi

        double usdToVndDouble = usdamount * usdratte;
        double eurToVndDouble = uramount * urrate;
        double totalVndDouble = usdToVndDouble + eurToVndDouble;
        // ép kiểu double sang long
        long officialvndamount = (long) totalVndDouble;
        double truncationLoss = totalVndDouble - (double) officialvndamount;

        // ép kiểu tự động sang double
        double auditReportvalue = officialvndamount;

        // phân chia tờ tiền 500k
        long note50 = officialvndamount / 500000;
        long remainingAmount = officialvndamount % 500000;
        // xuất hóa đơn

        System.out.printf("""
                +-------------------------------------------------------------------+
                |               BÁO CÁO CHUYỂN ĐỔI NGOẠI TỆ HỐI ĐOÁI                |
                +-------------------------------------------------------------------+
                | 1. Giá trị USD chuyển đổi (double)  :            %,20.2f VNĐ |
                | 2. Giá trị EUR chuyển đổi (double)  :            %,20.2f VNĐ |
                | 3. Tổng giá trị chính xác (double)  :            %,20.2f VNĐ |
                +-------------------------------------------------------------------+
                | QUY TRÌNH ÉP KIỂU DỮ LIỆU (TYPE CASTING ANALYSIS)                 |
                | - Chốt sổ kế toán (Narrowing -> long) :          %d VNĐ    |
                | - Phần dư thập phân bị cắt (Loss)    :                  %.2f VNĐ  |
                | - Giá trị kiểm toán (Widening -> dbl) :          %,20.2f VNĐ |
                +-------------------------------------------------------------------+
                | PHÂN TÍCH CHI TRẢ TIỀN MẶT (MỆNH GIÁ 500,000 VNĐ)                 |
                | - Số tờ tiền 500,000 VNĐ tối đa       :                 %d tờ      |
                | - Số tiền lẻ còn lại (Toán tử %%)     :            %d VNĐ     |
                +-------------------------------------------------------------------+
                """,
                usdToVndDouble,
                eurToVndDouble,
                totalVndDouble,
                officialvndamount,
                truncationLoss,
                auditReportvalue,
                note50,
                remainingAmount
                );
    }
}

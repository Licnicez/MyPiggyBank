package com.learning;

public class Main {
    public static void main(String[] args) {
        // สร้างกระปุกใบแรก
        PiggyBank piggy1 = new PiggyBank("น้องพอใจ");

        // ดูเงินครั้งแรก
        piggy1.showMoney();

        // หยอดเงิน
        piggy1.addMoney(20);
        piggy1.addMoney(50);

        // ดูเงินอีกครั้ง
        piggy1.showMoney();
    }
}

package com.learning;

public class Main {

    // ---------- Class PiggyBank ----------
    static class PiggyBank {
        private String ownerName;
        private double money;

        // Constructor
        public PiggyBank(String ownerName) {
            this.ownerName = ownerName;
            this.money = 0.0;
        }

        // Method: addMoney
        public void addMoney(double amount) {
            this.money += amount;
            System.out.println("หยอดเงินใส่กระปุกของ " + ownerName + " จำนวน " + amount + " บาท");
        }

        // Method: showMoney
        public void showMoney() {
            System.out.println("กระปุกของ " + ownerName + " มีเงินทั้งหมด " + money + " บาท");
        }
    }

    // ---------- Main Method ----------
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

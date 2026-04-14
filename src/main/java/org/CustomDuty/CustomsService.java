package org.CustomDuty;

public class CustomsService {
    static final double PENNY_FEE = 0.01;
    static final int RUB_FEE = 100;
    public static int feeCalc(int weightKg, int price) {
        return (int)(PENNY_FEE * price + weightKg * RUB_FEE);
    }
}
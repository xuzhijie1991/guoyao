package com.kingdee.eas.custom.gl.stopstartofinterest.utils;
import java.util.List;

public class XIRRCalculator {

    /**
     * 计算XIRR（与Excel结果一致）
     * @param cashFlows 每日现金流（第0天是初始投资，后续是每日收益）
     * @return 年化收益率（如0.15表示15%）
     * @throws IllegalArgumentException 如果现金流无效
     */
    public static double calculateXIRR(List<Double> cashFlows) {
        // 检查现金流有效性（至少有一个正和一个负值）
        if (!isValidCashFlow(cashFlows)) {
            throw new IllegalArgumentException("现金流必须包含至少一个正值和一个负值");
        }

        // Excel默认参数：初始猜测值0.1，容差1e-6，最大迭代100次
        double guess = 0.1;
        final double tolerance = 1e-6;
        final int maxIterations = 1000;

        double xirr = guess;
        int iterations = 0;

        while (iterations < maxIterations) {
            double npv = calculateNPV(cashFlows, xirr);
            double derivative = calculateDerivative(cashFlows, xirr);

            double newXirr = xirr - npv / derivative;

            // 检查是否收敛
            if (Math.abs(newXirr - xirr) < tolerance) {
                return newXirr/365;
            }

            xirr = newXirr;
            iterations++;
        }

        throw new RuntimeException("XIRR计算未收敛，请检查现金流数据");
    }

    // 检查现金流是否有效（至少一个正、一个负）
    private static boolean isValidCashFlow(List<Double> cashFlows) {
        boolean hasPositive = false;
        boolean hasNegative = false;
        for (double value : cashFlows) {
            if (value > 0) hasPositive = true;
            if (value < 0) hasNegative = true;
        }
        return hasPositive && hasNegative;
    }

    // 计算净现值（NPV），按每日折现（匹配Excel的365天年化）
    private static double calculateNPV(List<Double> cashFlows, double rate) {
        double npv = 0.0;
        for (int i = 0; i < cashFlows.size(); i++) {
            npv += cashFlows.get(i) / Math.pow(1 + rate, i / 365.0);
        }
        return npv;
    }

    // 计算导数（牛顿迭代法用）
    private static double calculateDerivative(List<Double> cashFlows, double rate) {
        double derivative = 0.0;
        for (int i = 0; i < cashFlows.size(); i++) {
            double term = cashFlows.get(i) * (-i / 365.0) / Math.pow(1 + rate, (i / 365.0) + 1);
            derivative += term;
        }
        return derivative;
    }
}
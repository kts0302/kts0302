void main() {
    double purchaseCost = 1015000;
    double profitRate = 0.30;
    double taxRate = 0.10;

    double sellingPrice = purchaseCost * (1 + profitRate);

    double outputTax = sellingPrice * taxRate;

    double inputTax = purchaseCost * taxRate;

    double finalTax = outputTax - inputTax;

    System.out.println("--- 부가가치세 및 납부세액 계산 결과 ---");
    System.out.printf("매입원가: %.0f원\n", purchaseCost);
    System.out.printf("정가 (매출액): %.0f원\n", sellingPrice);
    System.out.printf("매출 세액: %.0f원\n", outputTax);
    System.out.printf("매입 세액: %.0f원\n", inputTax);
    System.out.printf("관할 세무서에 낼 세금액 (납부세액): %.0f원\n", finalTax);

}

void main() {

    Scanner scanner = new Scanner(System.in);
    int n = 10;
    String[] names = new String[n];
    double[] weights = new double[n];
    double sum = 0;

    System.out.println("=== 학생 10명 몸무게 통계 프로그램 ===");
    for (int i = 0; i < n; i++) {
        System.out.print((i + 1) + "번째 학생 이름 입력: ");
        names[i] = scanner.next();
        System.out.print(names[i] + " 학생의 몸무게 입력 (30.0 ~ 120.0 Kg): ");
        weights[i] = scanner.nextDouble();

        if (weights[i] < 30.0 || weights[i] > 120.0) {
            System.out.println("범위 오류! 30.0 ~ 120.0 사이로 다시 입력하세요.");
            i--;
            continue;
        }
        sum += weights[i];
    }

    double average = sum / n;

    // 평균 이상자 수 카운트
    int aboveAvgCount = 0;
    for (double w : weights) {
        if (w >= average) {
            aboveAvgCount++;
        }
    }
    double aboveAvgRatio = (double) aboveAvgCount / n * 100.0;

    // 버블 정렬을 이용한 몸무게 기준 오름차순 정렬 (이름과 체중 동시 이동)
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - 1 - i; j++) {
            if (weights[j] > weights[j + 1]) {
                // 체중 교환
                double tempW = weights[j];
                weights[j] = weights[j + 1];
                weights[j + 1] = tempW;
                // 이름 교환
                String tempN = names[j];
                names[j] = names[j + 1];
                names[j + 1] = tempN;
            }
        }
    }

    System.out.println("\n--- [몸무게 통계 분석 결과] ---");
    System.out.printf("전체 학생 평균 몸무게: %.1f Kg\n", average);
    System.out.printf("평균 이상자 비율: %.1f%% (%d명 / %d명)\n", aboveAvgRatio, aboveAvgCount, n);

    System.out.println("\n[몸무게 하위 2명]");
    System.out.println("1위: " + names[0] + " (" + weights[0] + " Kg)");
    System.out.println("2위: " + names[1] + " (" + weights[1] + " Kg)");

    System.out.println("\n[몸무게 상위 2명]");
    System.out.println("1위: " + names[n - 1] + " (" + weights[n - 1] + " Kg)");
    System.out.println("2위: " + names[n - 2] + " (" + weights[n - 2] + " Kg)");
}

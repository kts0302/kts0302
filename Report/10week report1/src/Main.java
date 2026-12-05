//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {

    Scanner scanner = new Scanner(System.in);
    double[] scores = new double[7];

    System.out.println("=== 홍길동 선수 체조 경기 채점 시스템 ===");
    System.out.println("7인의 채점관 점수를 입력하세요 (60.0점 ~ 100.0점):");

    for (int i = 0; i < 7; i++) {
        System.out.print((i + 1) + "번 채점관 점수: ");
        scores[i] = scanner.nextDouble();

        if (scores[i] < 60.0 || scores[i] > 100.0) {
            System.out.println("  [주의] 점수는 60.0점 이상 100.0점 이하이어야 합니다.");
        }
    }

    Arrays.sort(scores);

    double sum = 0.0;
    for (int i = 1; i < 6; i++) {
        sum += scores[i];
    }

    double finalScore = sum / 5.0;

    System.out.println("\n----------------------------------------");
    System.out.println("[채점 결과 요약]");
    System.out.println("- 제외된 최저점: " + scores[0]);
    System.out.println("- 제외된 최고점: " + scores[6]);
    System.out.printf("- 홍길동 선수의 최종 점수: %.2f점\n", finalScore);
    System.out.println("----------------------------------------");






}

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("초기 높이 X(m)를 입력하세요: ");
    double height = scanner.nextDouble();

    double totalDistance = 0.0;
    double currentHeight = height;

    for (int i = 1; i <= 10; i++) {

        System.out.printf("공의 %d번째 낙하 높이: %.4f m\n", i, currentHeight);
        if (i == 1) {
            totalDistance += currentHeight; // 첫 번째 낙하 거리
        } else {
            totalDistance += currentHeight * 2; // 올라간 거리 + 내려온 거리
        }

        currentHeight = currentHeight * 2.0 / 3.0;
    }
    System.out.printf("총 이동 거리: %.4f m\n", totalDistance);

}

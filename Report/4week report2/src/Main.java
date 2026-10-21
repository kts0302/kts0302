//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner scanner = new Scanner(System.in);

    // 1. 몸무게 입력받기
    System.out.print("지구에서의 몸무게(kg)를 입력하세요: ");
    double weight = scanner.nextDouble();

    // 2. 사칙연산(곱셈)으로 달에서의 몸무게 계산
    double moon = weight * 0.165;

    // 3. printf를 활용한 형식 지정 출력
    // %.2f : 소수점 아래 2자리까지 출력
    System.out.printf("지구에서의 몸무게: %.1fkg\n", weight);
    System.out.printf("달에서의 몸무게: %.2fkg\n", moon);
}

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {

    Scanner scanner = new Scanner(System.in);

    System.out.print("첫 번째 변 a 입력: ");
    int a = scanner.nextInt();
    System.out.print("두 번째 변 b 입력: ");
    int b = scanner.nextInt();
    System.out.print("세 번째 변 c 입력: ");
    int c = scanner.nextInt();

    System.out.println("첫 번째 변 a : " + a);
    System.out.println("두 번째 변 b : " + b);
    System.out.println("세 번째 변 c : " + c);

    if (a + b <= c || a + c <= b || b + c <= a) {
        System.out.println("삼각형 아님");
        scanner.close();
        return;
    }

    System.out.println("삼각형이 성립합니다.");

    String type = "";
    if (a == b && b == c) {
        type = "정 삼각형";
    } else if (a == b || b == c || c == a) {
        type = "이등변 삼각형";
    } else {
        // 직각 삼각형 판별 (피타고라스 정리 만족 여부 확인)
        boolean isRightAngle = (a * a + b * b == c * c) ||
                (a * a + c * c == b * b) ||
                (b * b + c * c == a * a);
        if (isRightAngle) {
            type = "일반 삼각형 (직각 삼각형)";
        } else {
            type = "일반 삼각형";
        }
    }
    System.out.println("삼각형의 종류 : " + type);

    double s = (a + b + c) / 2.0;
    double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

    System.out.printf("삼각형의 면적 : %.2f cm²\n", area);

}


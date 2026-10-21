//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner scanner = new Scanner(System.in);

    // 1. 판매금액 입력 받기
    System.out.print("판매금액 입력 : ");
    int total = scanner.nextInt();

    // 2. 사칙연산 계산
    // 공급가액(금액) = 판매금액 * 10 / 11
    int price = total * 10 / 11;

    // 부가가치세(세금) = 판매금액 - 공급가액
    int vat = total - price;

    // 3. printf를 사용한 결과 출력
    // %,d는 정수를 천 단위 쉼표(,)가 포함된 형식으로 출력합니다.
    System.out.println();
    System.out.printf("금액 : %,d원%n", price);
    System.out.printf("세금 : %,d원%n", vat);
}

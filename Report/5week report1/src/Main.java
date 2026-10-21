//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner scanner = new Scanner(System.in);

    // 3개의 정수 입력받기
    System.out.print("3개의 정수를 입력하세요 (공백으로 구분): ");
    int num1 = scanner.nextInt();
    int num2 = scanner.nextInt();
    int num3 = scanner.nextInt();

    if (num1 == 0 && num2 == 0 && num3 == 0) {
        System.out.println("모두 0");
    } else if (num1 > 0 && num2 > 0 && num3 > 0) {
        System.out.println("모두 양수");
    } else if (num1 < 0 || num2 < 0 || num3 < 0) {
        System.out.println("음수 포함");
    } else {

        System.out.println("그 외의 조합");
    }
}

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {

    Scanner keyborad = new Scanner(System.in);

    System.out.print("섭씨 온도를 입력하세요(°C): ");
    double celsius = keyborad.nextDouble();

    // 화씨 온도 변환 공식 (정수 나눗셈 방지를 위해 9.0 / 5.0 사용)
    double fahrenheit = celsius * 9.0 / 5.0 + 32.0;

    // 소수점 둘째 자리까지 정형화 출력
    System.out.printf("섭씨 %.2f°C -> 화씨 %.2f°F%n", celsius, fahrenheit);

}

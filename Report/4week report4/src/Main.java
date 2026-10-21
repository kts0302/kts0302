//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner scanner = new Scanner(System.in);

    // 1. 변수 선언 및 입력 안내
    System.out.print("직육면체 가로 세로 높이 입력 : ");

    int width = scanner.nextInt();   // 가로
    int length = scanner.nextInt();  // 세로
    int height = scanner.nextInt();  // 높이

    // 2. 부피 계산
    int vol = width * length * height;

    // 3. 결과 출력
    System.out.println("직육면체 가로 = " + width + " Cm");
    System.out.println("직육면체 세로 = " + length + " Cm");
    System.out.println("직육면체 높이 = " + height + " Cm");
    System.out.println("직육면체 부피 = " + vol + " Cm²");
}

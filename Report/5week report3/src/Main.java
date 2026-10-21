//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    System.out.print("초(seconds)를 입력하세요: ");
    int totalSeconds = scanner.nextInt();

    int hours = totalSeconds / 3600;
    int remainingSecondsAfterHours = totalSeconds % 3600;
    int minutes = remainingSecondsAfterHours / 60;
    int seconds = remainingSecondsAfterHours % 60;

    System.out.println(totalSeconds + " 초 = " + hours + " 시간 " + minutes + " 분 " + seconds + " 초");
}

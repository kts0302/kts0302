//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("당신의 JAVA 점수 입력 : ");
    int score = scanner.nextInt();

    char grade = 'F';
    char plusZero = '0';

    if (score >= 60 && score <= 100) {
        int div = score / 10;
        int mod = score % 10;

        grade = (char) ('A' + (10 - div));
        if (div == 10) {
            grade = 'A';
            if (score == 100) {
                plusZero = '+';
            } else if (mod >= 5) {
                plusZero = '+';
            } else {
                plusZero = '0';
            }

            System.out.printf("\n입력 점수 : " + score);
            System.out.println("학점 : " + grade + plusZero);

        }
        }
    }


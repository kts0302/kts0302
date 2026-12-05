//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {

    Scanner scanner = new Scanner(System.in);

    System.out.print("ISBN 처음 12자리 숫자를 입력하세요: ");
    String input = scanner.nextLine().trim().replace("-", "");

    // 입력된 자릿수 검증
    if (input.length() != 12) {
        System.out.println("오류: 처음 12자리를 정확히 입력해주세요.");
        scanner.close();
        return;
    }

    int sum = 0;

    // 12자리에 가중치 1과 3을 번갈아 곱하여 합산
    for (int i = 0; i < 12; i++) {
        int digit = Character.getNumericValue(input.charAt(i));
        int weight = (i % 2 == 0) ? 1 : 3; // 짝수 인덱스는 1, 홀수 인덱스는 3
        sum += digit * weight;
    }

    // 모듈 10 알고리즘 적용
    int remainder = sum % 10;
    int checkDigit = 10 - remainder;

    if (checkDigit == 10) {
        checkDigit = 0;
    }

    // 결과 출력
    System.out.println("\n--- [ISBN 체크기호 계산 결과] ---");
    System.out.println("가중치 적용 총합: " + sum);
    System.out.println("10으로 나눈 나머지: " + remainder);
    System.out.println("계산된 체크 기호: " + checkDigit);
    System.out.println("최종 완성된 ISBN: " + input + "-" + checkDigit);

        }


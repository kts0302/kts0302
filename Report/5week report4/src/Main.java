//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("구매 금액을 입력하세요: ");
    int price = scanner.nextInt();

    System.out.print("멤버십 회원인가요? (true / false): ");
    boolean isMember = scanner.nextBoolean();

    if (price < 0) {
        System.out.println("오류: 구매 금액은 음수일 수 없습니다.");
    }
    else {
    }

    if (price >= 50000 || (isMember && price >= 30000)) {
        System.out.println("무료배송 대상입니다.");
    } else {
        System.out.println("무료배송 대상이 아닙니다.[cite: 1]");
    }
}


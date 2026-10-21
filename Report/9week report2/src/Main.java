//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {

    System.out.println("=== do-while 문을 이용한 닭과 개 구하기 ===");

    int chicken = 0;

    do {
        int dog = 37 - chicken; // 닭과 개의 합은 37마리

        // 다리의 합이 102개인지 확인
        if ((2 * chicken) + (4 * dog) == 102) {
            System.out.println("닭: " + chicken + "마리, 개: " + dog + "마리");
        }

        chicken++;
    } while (chicken <= 37);
}


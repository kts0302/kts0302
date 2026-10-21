//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {

    int wellDepth = 300;
    int currentHeight = 0;
    int day = 0;

    while (currentHeight < wellDepth) {
        day++;

        currentHeight += 55;

        if (currentHeight >= wellDepth) {
            break;
        }

        currentHeight -= 13;

        System.out.println(day + "일차 밤 미끄러진 후 현재 높이: " + currentHeight + "cm");
    }

    System.out.println("\n[결과]");
    System.out.println("달팽이는 총 " + day + "일 만에 우물을 탈출했습니다.");

    if (day <= 7) {
        System.out.println("따라서 방울꽃이 시들기 전(일주일 안)에 그 결을 지킬 수 있습니다! (Y)");
    } else {
        System.out.println("방울꽃이 시들기 전에 탈출할 수 없습니다. (N)");
    }

}

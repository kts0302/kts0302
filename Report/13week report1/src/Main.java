//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {


    Scanner keyboard = new Scanner(System.in);

        // 6교시(행: 0~5), 월~금(열: 0~4) 시간표 배열 생성
        String[][] timetable = new String[6][5];
        String[] days = {"월", "화", "수", "목", "금"};

        // 빈 칸 초기화
        for (int row = 0; row < timetable.length; row++) {
            for (int col = 0; col < timetable[row].length; col++) {
                timetable[row][col] = "빈칸";
            }
        }

        System.out.println("=== 이번 학기 시간표 입력 (종료하려면 '끝' 입력) ===");

        while (true) {
            System.out.print("\n배치할 수업명 입력 (종료: 끝): ");
            String subject = keyboard.nextLine().trim();

            if (subject.equals("끝")) {
                System.out.println("입력을 종료합니다.");
                break;
            }

            if (subject.isEmpty()) {
                System.out.println("수업명을 입력해주세요.");
                continue;
            }

            // 1. 중복 수업명 체크
            boolean isDuplicate = false;
            for (int row = 0; row < timetable.length; row++) {
                for (int col = 0; col < timetable[row].length; col++) {
                    if (timetable[row][col].equals(subject)) {
                        isDuplicate = true;
                        break;
                    }
                }
                if (isDuplicate) break;
            }

            if (isDuplicate) {
                System.out.println("[알림] 이미 시간표에 등록된 수업입니다. 다른 수업명을 입력하세요.");
                continue;
            }

            // 2. 요일 및 교시 입력
            System.out.print("요일 입력 (월/화/수/목/금): ");
            String dayInput = keyboard.nextLine().trim();

            int colIndex = -1;
            for (int i = 0; i < days.length; i++) {
                if (days[i].equals(dayInput)) {
                    colIndex = i;
                    break;
                }
            }

            if (colIndex == -1) {
                System.out.println("[오류] 올바른 요일(월~금)을 입력하세요.");
                continue;
            }

            System.out.print("교시 입력 (1~6): ");
            int period;
            if (keyboard.hasNextInt()) {
                period = keyboard.nextInt();
                keyboard.nextLine(); // 개행 문자 제거
            } else {
                System.out.println("[오류] 숫자로 1~6 사이의 교시를 입력하세요.");
                keyboard.nextLine();
                continue;
            }

            if (period < 1 || period > 6) {
                System.out.println("[오류] 교시는 1부터 6까지만 입력할 수 있습니다.");
                continue;
            }

            int rowIndex = period - 1;

            // 해당 칸에 이미 다른 수업이 있는지 확인
            if (!timetable[rowIndex][colIndex].equals("빈칸")) {
                System.out.println("[알림] " + dayInput + "요일 " + period + "교시에는 이미 '"
                        + timetable[rowIndex][colIndex] + "' 수업이 있습니다.");
                continue;
            }

            // 3. 시간표에 수업 배치
            timetable[rowIndex][colIndex] = subject;

            // 4. 전체 시간표 출력 (Report 0의 2차원 배열 출력 방식 활용)
            System.out.println("\n--- 현재 전체 시간표 ---");
            System.out.printf("%-6s %-8s %-8s %-8s %-8s %-8s%n", "교시", "월", "화", "수", "목", "금");
            for (int row = 0; row < timetable.length; row++) {
                System.out.printf("%-6s ", (row + 1) + "교시");
                for (int col = 0; col < timetable[row].length; col++) {
                    System.out.printf("%-8s ", timetable[row][col]);
                }
                System.out.println();
            }
        }

        keyboard.close();
    }



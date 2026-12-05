//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
    void main() {
        Scanner keyboard = new Scanner(System.in);

        // 1. 2x2 원본 행렬 입력 (1배)
        int[][] base = new int[2][2];
        System.out.println("2x2 행렬의 원소 4개를 입력하세요:");
        for (int row = 0; row < base.length; row++) {
            for (int col = 0; col < base[row].length; col++) {
                base[row][col] = keyboard.nextInt();
            }
        }

        // 2. 4x4 결과 행렬 생성 및 배치
        int[][] result = new int[4][4];

        for (int row = 0; row < 2; row++) {
            for (int col = 0; col < 2; col++) {
                int val = base[row][col];

                result[row][col] = val;           // 좌상단 (1배)
                result[row][col + 2] = val * 2;   // 우측 (2배)
                result[row + 2][col] = val * 3;   // 하단 (3배)
                result[row + 2][col + 2] = val * 4; // 우측 하단 (4배)
            }
        }

        // 3. 4x4 행렬 출력
        System.out.println("\n=== 4x4 결과 행렬 ===");
        for (int row = 0; row < result.length; row++) {
            for (int col = 0; col < result[row].length; col++) {
                System.out.printf("%4d", result[row][col]);
            }
            System.out.println();
        }

        keyboard.close();
    }



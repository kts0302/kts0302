//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {

        Scanner sc = new Scanner(System.in);

    int classCnt = 2; // 1학년 2개 반
    int maxStu = 10;  // 반별 최대 10명

    int[] stuCount = new int[classCnt];               // 각 반의 실제 학생 수
    String[][] id = new String[classCnt][maxStu];     // 학번
    String[][] name = new String[classCnt][maxStu];   // 이름
    int[][][] score = new int[classCnt][maxStu][6];   // [반][학생][0:국어, 1:영어, 2:수학, 3:총점, 4:반석차, 5:학년석차]
    double[][] avg = new double[classCnt][maxStu];    // 평균

    // 1. 반별 학생 정보 및 성적 입력
    for (int c = 0; c < classCnt; c++) {
        System.out.print((c + 1) + "반 학생 수 입력 (최대 10명) : ");
        stuCount[c] = sc.nextInt();

        for (int i = 0; i < stuCount[c]; i++) {
            System.out.print("[" + (c + 1) + "반] " + (i + 1) + "번 학생 학번 : ");
            id[c][i] = sc.next();

            System.out.print("[" + (c + 1) + "반] " + (i + 1) + "번 학생 이름 : ");
            name[c][i] = sc.next();

            System.out.print("[" + (c + 1) + "반] " + name[c][i] + " 학생의 국어 성적 : ");
            score[c][i][0] = sc.nextInt();

            System.out.print("[" + (c + 1) + "반] " + name[c][i] + " 학생의 영어 성적 : ");
            score[c][i][1] = sc.nextInt();

            System.out.print("[" + (c + 1) + "반] " + name[c][i] + " 학생의 수학 성적 : ");
            score[c][i][2] = sc.nextInt();

            // 총점 및 평균 계산
            score[c][i][3] = score[c][i][0] + score[c][i][1] + score[c][i][2];
            avg[c][i] = score[c][i][3] / 3.0;
            System.out.println();
        }
    }

    // 2. 반 석차 및 학년 석차 계산
    for (int c = 0; c < classCnt; c++) {
        for (int i = 0; i < stuCount[c]; i++) {
            int cRank = 1;
            int gRank = 1;

            // 반 석차 (같은 반 비교)
            for (int j = 0; j < stuCount[c]; j++) {
                if (score[c][j][3] > score[c][i][3]) {
                    cRank++;
                }
            }

            // 학년 석차 (전체 반 비교)
            for (int c2 = 0; c2 < classCnt; c2++) {
                for (int j = 0; j < stuCount[c2]; j++) {
                    if (score[c2][j][3] > score[c][i][3]) {
                        gRank++;
                    }
                }
            }

            score[c][i][4] = cRank;
            score[c][i][5] = gRank;
        }
    }

    // 3. 반 석차 기준 오름차순 정렬
    for (int c = 0; c < classCnt; c++) {
        for (int i = 0; i < stuCount[c] - 1; i++) {
            for (int j = i + 1; j < stuCount[c]; j++) {
                if (score[c][i][4] > score[c][j][4]) {
                    // 학번 교환
                    String tmpId = id[c][i];
                    id[c][i] = id[c][j];
                    id[c][j] = tmpId;

                    // 이름 교환
                    String tmpName = name[c][i];
                    name[c][i] = name[c][j];
                    name[c][j] = tmpName;

                    // 성적/총점/석차 배열 교환
                    int[] tmpScore = score[c][i];
                    score[c][i] = score[c][j];
                    score[c][j] = tmpScore;

                    // 평균 교환
                    double tmpAvg = avg[c][i];
                    avg[c][i] = avg[c][j];
                    avg[c][j] = tmpAvg;
                }
            }
        }
    }

    // 4. 결과 출력 (슬라이드 출력 예시 형식 반영)
    for (int c = 0; c < classCnt; c++) {
        double classSumAvg = 0;

        System.out.println((c + 1) + "반");
        System.out.println("=========================================================================");
        System.out.println("학번\t이름\t국어\t영어\t수학\t총점\t평균\t반석차\t학년석차");
        System.out.println("=========================================================================");

        for (int i = 0; i < stuCount[c]; i++) {
            classSumAvg += avg[c][i];
            System.out.printf("%s\t%s\t%d\t%d\t%d\t%d\t%.2f\t%d\t%d\n",
                    id[c][i],
                    name[c][i],
                    score[c][i][0],
                    score[c][i][1],
                    score[c][i][2],
                    score[c][i][3],
                    avg[c][i],
                    score[c][i][4],
                    score[c][i][5]);
        }

        System.out.println("=========================================================================");
        System.out.printf("\t\t학급 평균 : %.6f\n\n", (classSumAvg / stuCount[c]));
    }


}








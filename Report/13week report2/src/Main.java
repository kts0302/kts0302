//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner keyboard = new Scanner(System.in);

    // A ~ Z에 대응하는 모스 부호 배열
    String[] alphabetMorse = {
            ".-",   // A
            "-...", // B
            "-.-.", // C
            "-..",  // D
            ".",    // E
            "..-.", // F
            "--.",  // G
            "....", // H
            "..",   // I
            ".---", // J
            "-.-",  // K
            ".-..", // L
            "--",   // M
            "-.",   // N
            "---",  // O
            ".--.", // P
            "--.-", // Q
            ".-.",  // R
            "...",  // S
            "-",    // T
            "..-",  // U
            "...-", // V
            ".--",  // W
            "-..-", // X
            "-.--", // Y
            "--.."  // Z
    };

    System.out.print("영어 문장을 입력하세요: ");
    String input = keyboard.nextLine();

    // 대소문자 구분 없이 처리하기 위해 소문자로 변환
    String lowerInput = input.toLowerCase();
    StringBuilder morseResult = new StringBuilder();

    for (int i = 0; i < lowerInput.length(); i++) {
        char ch = lowerInput.charAt(i);

        if (ch >= 'a' && ch <= 'z') {
            morseResult.append(alphabetMorse[ch - 'a']).append(" ");
        } else if (ch == ' ') {
            morseResult.append("/ ");
        } else {
            // 알파벳과 공백 외 문자는 그대로 표기
            morseResult.append(ch).append(" ");
        }
    }

    System.out.println("\n=== 모스 부호 변환 결과 ===");
    System.out.println(morseResult.toString().trim());

    keyboard.close();
}


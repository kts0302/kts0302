void main() {
    Scanner keyborad = new Scanner(System.in);

    System.out.print("학교를 입력하세요: ");
    String school = keyborad.nextLine();
    System.out.print("이름을 입력하세요: ");
    String name = keyborad.nextLine();
    System.out.print("나이를 입력하세요: ");
    int age = keyborad.nextInt();
    System.out.print("성별을 입력하세요(남/여): ");
    char gender = keyborad.next().charAt(0);
    System.out.print("신장을 입력하세요(cm): ");
    float height = keyborad.nextFloat();
    System.out.print("체중을 입력하세요(kg): ");
    float weight = keyborad.nextFloat();

    System.out.println("\n*******************");
    System.out.printf("학교 : %s%n", school);
    System.out.printf("이름 : %s%n", name);
    System.out.printf("나이 : %d%n", age);
    System.out.printf("성별 : %c(여)%n", gender);
    System.out.printf("신장 : %.1f Cm%n", height);
    System.out.printf("체중 : %.1f Kg%n", weight);
    System.out.println("*******************");

}

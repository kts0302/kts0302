void main() {

    Scanner keyboard = new Scanner(System.in);
    int age;

    System.out.println("**** 체육관 입장료 계산 ****");
    System.out.print("\t나이 : ");
    age = keyboard.nextInt();


    int fee = (age >= 18) ? 4000 : ((age >= 13) ? 3000 : ((age >= 7) ? 1000 : 0));

    System.out.println("\t입장료 : " + fee + "원");

}


void main() {

    Scanner keyboard = new Scanner(System.in);

    final float DON = 3.75f; // 한돈의 무게 3.75g
    final int GOLD = 775000; // 금 1돈의 가격
    float weight;


    System.out.print("당신의 몸무게는 ?");
    weight = keyboard.nextFloat();

    int weight1 = (int) weight;
    float remainder = weight - weight1;

    int gram = (int) (weight1 * 1000 + remainder * 1000);

    int gram1 = (int) (weight * 1000);

    System.out.printf("%,1f kg = %,d (%,d) gram\n ", weight,gram,gram1);
}
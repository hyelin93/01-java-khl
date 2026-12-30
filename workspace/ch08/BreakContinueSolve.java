package ch08;

public class BreakContinueSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] continue로 3의 배수 건너뛰기 ===");
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) {
                continue;
            }
            System.out.print(i + " "); // 1 2 4 5 7 8 10
        }
        System.out.println();

        System.out.println("\n=== [문제 2] break로 합계가 50을 넘는 순간 멈추기 ===");
        int sum = 0;
        int num = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
            num = i;
            if (sum > 50) {
                break;
            }
        }
        System.out.println("마지막 숫자: " + num + ", 누적 합: " + sum); // 마지막 숫자: 10, 누적 합: 55
    }
}
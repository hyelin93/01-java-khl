package ch07;

public class SwitchQuiz {
    public static void main(String[] args){
        // ADMIN일 경우 "관리자 권한" 출력
        // USER일 경우 "일반 사용자" 출력
        // 둘 다 아닐 경우 "권한 없음" 출력
        String role = "ADMIN";

        // SUN, SAT 경우 "주말" 출력
        // MON, TUE, WED, THU, FRI "평일" 출력
        // 그 외의 경우 "할 수 없음" 출력
        String day = "SUN";

        // 1이면 "하나"
        // 2이면 "둘"
        // 나머지는 "기타" 출력
        int number = 2; // 1 또는 2
        String result = "";

        System.out.println(result);
    }

}

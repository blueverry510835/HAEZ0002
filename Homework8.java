import java.util.HashMap;
import java.util.Scanner;

public class Homework8 {
    public static void main(String[] args) {
        // ID와 비밀번호 쌍을 해시맵에 저장
        HashMap<String, String> accounts = new HashMap<>();
        accounts.put("myId", "myPass");
        accounts.put("myId2", "myPass2");
        accounts.put("myId3", "myPass3");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("id와 password를 입력해주세요.");
            System.out.print("id : ");
            String id = scanner.nextLine().trim(); // 뒤 공백 무시

            // ID가 존재하지 않는 경우
            if (!accounts.containsKey(id)) {
                System.out.println("입력하신 id는 존재하지 않습니다. 다시 입력해주세요.");
                System.out.println();
                continue;
            }

            // ID가 존재하면 비밀번호 입력
            System.out.print("password : ");
            String password = scanner.nextLine().trim(); // 뒤 공백 무시

            if (accounts.get(id).equals(password)) {
                System.out.println("id와 비밀번호가 일치합니다.");
                break;
            } else {
                System.out.println("비밀번호가 일치하지 않습니다. 다시 입력해주세요.");
                System.out.println();
            }
        }

        scanner.close();
    }
}
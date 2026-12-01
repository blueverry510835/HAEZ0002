import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class Homework9 {
    public static void main(String[] args) {
        // db.txt 파일로부터 ID와 비밀번호 쌍을 읽어 해시맵에 저장
        HashMap<String, String> accounts = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("db.txt"))) { // 상대경로
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;            // 빈 줄은 건너뜀

                String[] pair = line.split("\\s+");      // 공백(스페이스/탭)으로 분리
                if (pair.length >= 2) {
                    accounts.put(pair[0].trim(), pair[1].trim());
                }
            }
        } catch (IOException e) {
            System.out.println("db.txt 파일을 읽을 수 없습니다: " + e.getMessage());
            return;
        }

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
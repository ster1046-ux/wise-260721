import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("== 명언 앱 ==");

        int lastNo = 0;

        List<WiseSaying> wiseSayings = new ArrayList<>();


        while (true) {
            System.out.print("명령) ");
            String cmd = sc.nextLine();


            if (cmd.equals("종료")) {
                break;
            } else if (cmd.equals("등록")) {
                System.out.print("명언 : ");
                String content = sc.nextLine();

                System.out.print("작가 : ");
                String author = sc.nextLine();

                int id = ++lastNo;

                WiseSaying w1 = new WiseSaying(id, content, author);
                wiseSayings.add(w1);

                System.out.println("%d번 명언이 등록되었습니다.".formatted(w1.id));


            } else if (cmd.equals("목록")) {
                System.out.println("번호 / 작가 / 명언");
                System.out.println("----------------------");

                for (int i = wiseSayings.size() - 1; i >= 0; i--) {
                    WiseSaying w1 = wiseSayings.get(i);
                    System.out.println("%d / %s / %s".formatted(w1.id, w1.author, w1.content));

                }
            } else if (cmd.startsWith("삭제?")) {

                String[] cmdBits = cmd.split("\\?");
                String[] queryStrBits = cmdBits[1].split("=");
                int id = Integer.parseInt(queryStrBits[1]);

                int targetId = id;
                boolean found = false;

                for(int i = 0; i < wiseSayings.size(); i++) {
                    WiseSaying w1 = wiseSayings.get(i);

                    if(w1.id == targetId) {
                        wiseSayings.remove(i);
                        System.out.println("%d번 명언이 삭제되었습니다.".formatted(targetId));
                        found = true;
                        break;
                    }
                }
                if(!found) {
                    System.out.println("%d번 명언은 존재하지 않습니다.".formatted(targetId));
                }



            }
        }
    }
}
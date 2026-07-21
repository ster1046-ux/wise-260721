public class App {

    loop:
    while(true) {
        System.out.println("명령) ");
        Strin cmd = sc.nextLine;

        switch(cmd) {
            case "종료" -> {
                System.out.println("명언 앱을 종료합니다.");
                break loop;
        }
            case "등록" -> actionWrite();
            case "목록" -> acitionList();
            case "삭제" => aciontDelete(rq);
            case "수정" => aciontModify(rq);
        }
    }
}


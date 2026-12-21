package dev.jpa.gittest1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeCont {
  public HomeCont() {
    System.out.println("-> HomeCont created.");
  }
  
  // URI Command 패턴 자동 지원, 'msg.seoul' 처럼 실제 존재하는 파일이 아님, 인터넷 주소를 명령어로 사용.
  // http://localhost:9101/ -> 주소 분석 -> GET/POST -> 메소드 실행
  @GetMapping(value={"/"})
  @ResponseBody  // 출력 내용이 html 파일의 내용임으로 브러우저가 바로 출력함.
  public String msg() {
    StringBuffer sb = new StringBuffer();
    sb.append("<h2>Git 테스트중...</h2>");
    sb.append("<h3>1차 수정</h3>");
    sb.append("<h3>2차 수정</h3>");
    sb.append("<h3>3차 수정</h3>");


    return sb.toString();
  }

}

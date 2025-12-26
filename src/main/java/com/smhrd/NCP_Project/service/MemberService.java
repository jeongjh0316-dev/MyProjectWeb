package com.smhrd.NCP_Project.service;

import com.smhrd.NCP_Project.dto.MemberDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MemberService {

    private ArrayList<MemberDTO> list = new ArrayList<MemberDTO>();
    // 회원번호
    private int cnt = 0;

    public MemberService(){
        MemberDTO m1 = new MemberDTO(++cnt, "박현우", 20, "남자", "010-1111-1111");
        MemberDTO m2 = new MemberDTO(++cnt, "신창용", 20, "남자", "010-1111-1111");
        MemberDTO m3 = new MemberDTO(++cnt, "염해명", 20, "남자", "010-1111-1111");
        MemberDTO m4 = new MemberDTO(++cnt, "정종혁", 20, "남자", "010-1111-1111");

        list.add(m1);
        list.add(m2);
        list.add(m3);
        list.add(m4);
    }

    // 전체 회원조회 기능
    public ArrayList<MemberDTO> memberList(){



        return list;
    }

    public void memberDelete(int num) {
        // 문제 ArrayList에서 num과 일치하는 회원의 정보를 삭제하시오.
        // 힌트. ArrayList에서 값을 가져올때 .get(번호);
        //      ArrayList에서 값을 삭제할때 .remove(번호);
        for(int i = 0; i<list.size(); i++){
            if(list.get(i).getNum() == num){
                list.remove(i);
            }
        }
    }

    public void memberInsert(MemberDTO dto) {
        dto.setNum(++cnt);
        list.add(dto);

    }
}

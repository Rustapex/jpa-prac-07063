package com.example.jpaPrac07063;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class MemberServiceTest {

    @Autowired
    MemberService memberService;

    @Test
    public void Test(){
       List<Member> members = memberService.getMemberList();
        System.out.println(members);
       assertTrue(members.size() ==5, "Member list should not be empty");
    }
}
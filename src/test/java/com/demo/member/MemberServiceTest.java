package com.demo.member;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MemberServiceTest {
    @Test void loadsFixture() {
        MemberMapper mapper = mock(MemberMapper.class);
        when(mapper.selectMember(1L)).thenReturn(new MemberResponse(1L,"test"));
        assertEquals("test", new MemberService(mapper).findMember(1L).nickname());
    }
}

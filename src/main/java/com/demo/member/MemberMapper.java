package com.demo.member;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface MemberMapper {
    int insertMember(SignupRequest request);
    MemberResponse selectMember(long id);
}

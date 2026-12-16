package com.demo.member;

import org.springframework.stereotype.Service;

@Service
public class MemberService {
    private final MemberMapper mapper;

    public MemberService(MemberMapper mapper) { this.mapper = mapper; }
    public int signup(SignupRequest request) { return mapper.insertMember(request); }
    public MemberResponse findMember(long id) { return mapper.selectMember(id); }
}

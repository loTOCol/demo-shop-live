package com.demo.member;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final MemberService service;

    public AuthController(MemberService service) { this.service = service; }
    @PostMapping("/signup")
    public int signup(@RequestBody SignupRequest body) { return service.signup(body); }
    @PostMapping("/login")
    public MemberResponse login(@RequestBody LoginRequest body) { return service.findMember(body.id()); }
}

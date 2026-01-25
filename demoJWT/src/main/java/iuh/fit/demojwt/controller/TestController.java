package iuh.fit.demojwt.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/public")
    public String publicApi() {
        return "Public OK";
    }

    @PostMapping("/secure")
    public String secureApi(@AuthenticationPrincipal Jwt jwt) {
        return "Secure OK, sub = " + jwt.getSubject();
    }
}

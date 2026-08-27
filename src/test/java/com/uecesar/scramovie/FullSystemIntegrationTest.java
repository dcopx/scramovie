package com.uecesar.scramovie;

import com.uecesar.scramovie.config.JwtTokenProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class FullSystemIntegrationTest {

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Test
    void testJwtGeneration() {
        String token = tokenProvider.generateAccessToken("admin");
        assertNotNull(token);
        assertTrue(tokenProvider.validateToken(token));
        assertEquals("admin", tokenProvider.getUsernameFromToken(token));
    }
}

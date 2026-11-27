package com.ipizza.auth.controller;

import com.ipizza.auth.config.RsaKeyProperties;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class JwksController {

    private final RsaKeyProperties rsaKeys;

    public JwksController(RsaKeyProperties rsaKeys) {
        this.rsaKeys = rsaKeys;
    }

    @GetMapping("/.well-known/jwks.json")
    public Map<String, Object> keys() {
        RSAKey key = new RSAKey.Builder(rsaKeys.publicKey())
                .keyID("ipizza-rsa-key-1")
                .build();
        return new JWKSet(key).toJSONObject();
    }
}

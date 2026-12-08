
package com.deepdetect;

import java.util.Map;
import java.util.HashMap;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecureCsrfController {

    private boolean watermarkEnabled = true;
    
    @GetMapping("/csrf-token")
    public Map<String, String> getCsrfToken(CsrfToken token) {

        Map<String, String> response = new HashMap<String, String>();

        response.put("token", token.getToken());
        response.put("headerName", token.getHeaderName());

        return response;
    }
    @PostMapping("/secure/settings/watermark")
    public String updateWatermark(
            @RequestParam boolean enabled) {

        watermarkEnabled = enabled;

        return "SECURE: Watermark setting updated to "
                + watermarkEnabled;
    }
}

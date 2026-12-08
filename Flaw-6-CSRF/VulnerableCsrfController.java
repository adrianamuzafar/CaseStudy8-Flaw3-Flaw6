
package com.deepdetect;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VulnerableCsrfController {

    private boolean watermarkEnabled = true;

    @PostMapping("/vulnerable/settings/watermark")
    public String updateWatermark(
            @RequestParam boolean enabled) {

        watermarkEnabled = enabled;

        return "VULNERABLE: Watermark setting updated to "
                + watermarkEnabled;
    }
}

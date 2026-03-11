package org.example.remoanalyzer.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.example.remoanalyzer.service.ProxyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/proxy")
@RequiredArgsConstructor
public class ProxyController {

    private final ProxyService proxyService;

    @RequestMapping("/**")
    public ResponseEntity<String> proxy(HttpServletRequest request) throws IOException {

        byte[] bodyBytes = request.getInputStream().readAllBytes();
        String body = bodyBytes.length > 0 ? new String(bodyBytes, StandardCharsets.UTF_8) : null;

        return proxyService.forward(request, body);

    }

}


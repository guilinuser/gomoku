package com.bigdata.wzq.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class GameController {

    @GetMapping("/api/status")
    public Map<String, String> status() {
        Map<String, String> result = new HashMap<>();
        result.put("status", "ok");
        result.put("game", "五子棋");
        return result;
    }
}

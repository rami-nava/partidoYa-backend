package com.partidoya.api.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.partidoya.api.model.PlayStyle;
import com.partidoya.api.model.Position;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/options")
@RequiredArgsConstructor
public class OptionsController {

    @GetMapping("/playstyles")
    public List<Map<String, String>> getPlayStyles() {
        return Arrays.stream(PlayStyle.values())
                .map(p -> Map.of("key", p.name(), "label", p.getDisplayName()))
                .toList();
    }

    @GetMapping("/positions")
    public List<Map<String, String>> getPositions() {
        return Arrays.stream(Position.values())
                .map(p -> Map.of("key", p.name(), "label", p.getDisplayName()))
                .toList();
    }
}

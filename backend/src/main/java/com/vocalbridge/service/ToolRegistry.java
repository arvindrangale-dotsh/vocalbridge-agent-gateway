package com.vocalbridge.service;

import com.vocalbridge.provider.Tool;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ToolRegistry {

    private final Map<String, Tool> tools = new HashMap<>();

    public ToolRegistry(List<Tool> list) {
        list.forEach(t -> tools.put(t.name(), t));
    }

    public Optional<Tool> get(String name) {
        return Optional.ofNullable(tools.get(name));
    }
}


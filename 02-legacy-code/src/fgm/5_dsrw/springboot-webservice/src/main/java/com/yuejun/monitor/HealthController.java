package com.yuejun.monitor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.management.ManagementFactory;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/health")
public class HealthController {

    private final long startTime = System.currentTimeMillis();

    @GetMapping("/ping")
    public Map<String, Object> ping() {
        Runtime runtime = Runtime.getRuntime();
        Map<String, Object> result = new HashMap<>();
        result.put("status", "UP");
        result.put("timestamp", System.currentTimeMillis());
        result.put("uptimeMillis", System.currentTimeMillis() - startTime);
        result.put("jvmUptimeMillis", ManagementFactory.getRuntimeMXBean().getUptime());
        result.put("freeMemory", runtime.freeMemory());
        result.put("totalMemory", runtime.totalMemory());
        result.put("maxMemory", runtime.maxMemory());
        result.put("availableProcessors", runtime.availableProcessors());
        return result;
    }
}

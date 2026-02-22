package com.example.musicstreamingapplication.security.service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeviceDetectorService {

    public String getDeviceName(HttpServletRequest request) {

        String agent = request.getHeader("User-Agent");

        if (agent == null) return "Unknown";

        if (agent.contains("Windows")) return "Windows PC";
        if (agent.contains("Android")) return "Android";
        if (agent.contains("iPhone")) return "iPhone";
        if (agent.contains("Mac")) return "Mac";

        return agent;
    }

    public String getDeviceId(HttpServletRequest request) {

        String ip = request.getRemoteAddr();
        String agent = request.getHeader("User-Agent");

        return UUID.nameUUIDFromBytes((ip + agent).getBytes()).toString();
    }
}


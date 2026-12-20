package com.example.chatflow.service;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class PresenceService {
    private final ConcurrentHashMap<String, Set<String>> sessionsByUser = new ConcurrentHashMap<>();

    public synchronized boolean userConnected(String username, String sessionId) {
        Set<String> sessions = sessionsByUser.computeIfAbsent(username, k -> ConcurrentHashMap.newKeySet());
        boolean firstSession = sessions.isEmpty();
        sessions.add(sessionId);
        return firstSession;
    }

    public synchronized boolean userDisconnected(String username, String sessionId) {
        Set<String> sessions = sessionsByUser.get(username);
        if (sessions == null) {
            return false;
        }
        sessions.remove(sessionId);
        if (sessions.isEmpty()) {
            sessionsByUser.remove(username);
            return true;
        }
        return false;
    }

    public synchronized Set<String> getOnlineUsers() {
        return new HashSet<>(sessionsByUser.keySet());
    }
}
package com.flashsale.x.agent.service;

public interface AgentService {
    String chat(Long userId, String sessionId, String message);
    String ops(String message);
}

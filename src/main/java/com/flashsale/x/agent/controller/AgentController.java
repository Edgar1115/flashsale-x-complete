package com.flashsale.x.agent.controller;

import com.flashsale.x.agent.dto.AgentChatRequest;
import com.flashsale.x.agent.dto.OpsAgentRequest;
import com.flashsale.x.agent.service.AgentService;
import com.flashsale.x.common.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/agent")
public class AgentController {

    private final AgentService agentService;

    @PostMapping("/chat")
    public Result<String> chat(@RequestBody @Valid AgentChatRequest request) {
        return Result.success(agentService.chat(request.getUserId(), request.getSessionId(), request.getMessage()));
    }

    @PostMapping("/ops")
    public Result<String> ops(@RequestBody @Valid OpsAgentRequest request) {
        return Result.success(agentService.ops(request.getMessage()));
    }
}

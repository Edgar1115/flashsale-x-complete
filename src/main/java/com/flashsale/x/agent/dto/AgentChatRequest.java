package com.flashsale.x.agent.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AgentChatRequest {
    @NotBlank(message = "消息不能为空")
    private String message;

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotBlank(message = "会话ID不能为空")
    private String sessionId;
}

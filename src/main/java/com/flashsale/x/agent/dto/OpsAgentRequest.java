package com.flashsale.x.agent.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OpsAgentRequest {
    @NotBlank(message = "消息不能为空")
    private String message;
}

package com.flashsale.x.agent.service.impl;

import com.flashsale.x.agent.service.AgentService;
import com.flashsale.x.agent.tool.CustomerToolService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class AgentServiceImpl implements AgentService {

    private final CustomerToolService customerToolService;

    @Override
    public String chat(Long userId, String sessionId, String message) {
        Long productId = extractLong(message, "商品");
        String orderNo = extractOrderNo(message);

        if (message.contains("库存") && productId != null) {
            return customerToolService.queryStock(productId);
        }
        if (message.contains("订单") && message.contains("取消") && orderNo != null) {
            return customerToolService.cancelOrder(orderNo);
        }
        if (message.contains("订单") && orderNo != null) {
            return customerToolService.queryOrder(orderNo);
        }
        if (message.contains("物流") && orderNo != null) {
            return customerToolService.queryLogistics(orderNo);
        }
        return "我是 FlashSale-X 智能客服。当前可处理：查询商品库存、查询订单、取消未支付订单、查询物流。请提供商品ID或订单号。";
    }

    @Override
    public String ops(String message) {
        if (message.contains("P99") || message.contains("延迟")) {
            return "运维诊断：建议先检查接口 P99、QPS、Redis 命中率和慢 SQL。当前版本为模拟诊断，后续可接入 Prometheus 与 ELK。";
        }
        if (message.contains("Redis") || message.contains("缓存")) {
            return "运维诊断：缓存异常时优先检查 Redis 连接、热点 Key、缓存命中率、缓存击穿风险。";
        }
        return "智能运维 Agent 当前支持延迟、缓存、错误日志等方向的模拟诊断。";
    }

    private Long extractLong(String message, String prefix) {
        Pattern pattern = Pattern.compile(prefix + "(\\d+)");
        Matcher matcher = pattern.matcher(message);
        if (matcher.find()) {
            return Long.valueOf(matcher.group(1));
        }
        Pattern anyNumber = Pattern.compile("(\\d+)");
        Matcher anyMatcher = anyNumber.matcher(message);
        if (anyMatcher.find()) {
            return Long.valueOf(anyMatcher.group(1));
        }
        return null;
    }

    private String extractOrderNo(String message) {
        Pattern pattern = Pattern.compile("FS[A-Z0-9]{10,}");
        Matcher matcher = pattern.matcher(message);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }
}

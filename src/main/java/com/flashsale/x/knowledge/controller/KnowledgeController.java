package com.flashsale.x.knowledge.controller;

import com.flashsale.x.common.result.Result;
import com.flashsale.x.knowledge.dto.KnowledgeDocCreateRequest;
import com.flashsale.x.knowledge.service.KnowledgeDocService;
import com.flashsale.x.knowledge.vo.KnowledgeSearchVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/knowledge")
public class KnowledgeController {

    private final KnowledgeDocService knowledgeDocService;

    @PostMapping("/docs")
    public Result<Long> createDoc(@RequestBody @Valid KnowledgeDocCreateRequest request) {
        return Result.success(knowledgeDocService.createDoc(request));
    }

    @GetMapping("/search")
    public Result<List<KnowledgeSearchVO>> search(@RequestParam String query,
                                                  @RequestParam(defaultValue = "5") Integer topK) {
        return Result.success(knowledgeDocService.search(query, topK));
    }
}

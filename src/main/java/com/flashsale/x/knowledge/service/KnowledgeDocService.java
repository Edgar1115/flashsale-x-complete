package com.flashsale.x.knowledge.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.flashsale.x.knowledge.dto.KnowledgeDocCreateRequest;
import com.flashsale.x.knowledge.entity.KnowledgeDoc;
import com.flashsale.x.knowledge.vo.KnowledgeSearchVO;

import java.util.List;

public interface KnowledgeDocService extends IService<KnowledgeDoc> {
    Long createDoc(KnowledgeDocCreateRequest request);
    List<KnowledgeSearchVO> search(String query, Integer topK);
}

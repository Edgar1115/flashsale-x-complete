package com.flashsale.x.knowledge.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.flashsale.x.knowledge.dto.KnowledgeDocCreateRequest;
import com.flashsale.x.knowledge.entity.KnowledgeDoc;
import com.flashsale.x.knowledge.mapper.KnowledgeDocMapper;
import com.flashsale.x.knowledge.service.KnowledgeDocService;
import com.flashsale.x.knowledge.vo.KnowledgeSearchVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class KnowledgeDocServiceImpl extends ServiceImpl<KnowledgeDocMapper, KnowledgeDoc> implements KnowledgeDocService {

    @Override
    public Long createDoc(KnowledgeDocCreateRequest request) {
        KnowledgeDoc doc = new KnowledgeDoc();
        doc.setTitle(request.getTitle());
        doc.setContent(request.getContent());
        doc.setCategory(request.getCategory());
        doc.setChunkCount(1);
        doc.setStatus(1);
        doc.setCreatedAt(LocalDateTime.now());
        doc.setUpdatedAt(LocalDateTime.now());
        save(doc);
        return doc.getId();
    }

    @Override
    public List<KnowledgeSearchVO> search(String query, Integer topK) {
        LambdaQueryWrapper<KnowledgeDoc> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(KnowledgeDoc::getStatus, 1);
        queryWrapper.and(StringUtils.hasText(query), wrapper -> wrapper
                .like(KnowledgeDoc::getTitle, query)
                .or()
                .like(KnowledgeDoc::getContent, query)
                .or()
                .like(KnowledgeDoc::getCategory, query));
        queryWrapper.last("LIMIT " + Math.max(1, Math.min(topK == null ? 5 : topK, 20)));
        return list(queryWrapper).stream().map(KnowledgeSearchVO::from).toList();
    }
}

package com.flashsale.x.knowledge.vo;

import com.flashsale.x.knowledge.entity.KnowledgeDoc;
import lombok.Data;

@Data
public class KnowledgeSearchVO {
    private Long id;
    private String title;
    private String category;
    private String content;

    public static KnowledgeSearchVO from(KnowledgeDoc doc) {
        KnowledgeSearchVO vo = new KnowledgeSearchVO();
        vo.setId(doc.getId());
        vo.setTitle(doc.getTitle());
        vo.setCategory(doc.getCategory());
        vo.setContent(doc.getContent());
        return vo;
    }
}

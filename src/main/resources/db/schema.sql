CREATE DATABASE IF NOT EXISTS flashsale_x DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE flashsale_x;

DROP TABLE IF EXISTS t_order;
DROP TABLE IF EXISTS t_seckill_product;
DROP TABLE IF EXISTS t_knowledge_doc;
DROP TABLE IF EXISTS t_product;

CREATE TABLE t_product (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    name        VARCHAR(128) NOT NULL COMMENT '商品名称',
    category_id BIGINT NOT NULL COMMENT '分类ID',
    price       DECIMAL(10,2) NOT NULL COMMENT '商品价格',
    stock       INT NOT NULL DEFAULT 0 COMMENT '总库存',
    version     INT NOT NULL DEFAULT 0 COMMENT '乐观锁版本号',
    status      TINYINT NOT NULL DEFAULT 1 COMMENT '状态：1上架，0下架',
    cover_url   VARCHAR(512) DEFAULT NULL COMMENT '商品封面图',
    description TEXT DEFAULT NULL COMMENT '商品描述',
    created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_category (category_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

CREATE TABLE t_seckill_product (
    id              BIGINT PRIMARY KEY AUTO_INCREMENT,
    product_id      BIGINT NOT NULL COMMENT '商品ID',
    seckill_price   DECIMAL(10,2) NOT NULL COMMENT '秒杀价格',
    total_stock     INT NOT NULL COMMENT '秒杀总库存',
    available_stock INT NOT NULL COMMENT '秒杀剩余库存',
    start_time      DATETIME NOT NULL COMMENT '开始时间',
    end_time        DATETIME NOT NULL COMMENT '结束时间',
    version         INT NOT NULL DEFAULT 0 COMMENT '乐观锁版本号',
    INDEX idx_product (product_id),
    INDEX idx_time (start_time, end_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='秒杀商品表';

CREATE TABLE t_order (
    id                  BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_no            VARCHAR(32) NOT NULL UNIQUE COMMENT '订单号',
    user_id             BIGINT NOT NULL COMMENT '用户ID',
    product_id          BIGINT NOT NULL COMMENT '商品ID',
    seckill_product_id  BIGINT NOT NULL COMMENT '秒杀商品ID',
    quantity            INT NOT NULL DEFAULT 1 COMMENT '数量',
    total_amount        DECIMAL(10,2) NOT NULL COMMENT '订单金额',
    status              TINYINT NOT NULL DEFAULT 0 COMMENT '0待支付 1已支付 2已取消 3已退款',
    created_at          DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    pay_deadline        DATETIME NOT NULL COMMENT '支付截止时间',
    INDEX idx_user (user_id),
    INDEX idx_order_no (order_no),
    INDEX idx_status_created (status, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

CREATE TABLE t_knowledge_doc (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    title       VARCHAR(256) NOT NULL COMMENT '标题',
    content     TEXT NOT NULL COMMENT '内容',
    category    VARCHAR(64) NOT NULL COMMENT '分类',
    chunk_count INT NOT NULL DEFAULT 0 COMMENT '切分后的块数',
    status      TINYINT NOT NULL DEFAULT 1 COMMENT '1生效 0失效',
    created_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_category (category),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='知识库文档表';

USE flashsale_x;

INSERT INTO t_product(name, category_id, price, stock, version, status, cover_url, description)
VALUES
('iPhone 15 Pro', 1, 7999.00, 100, 0, 1, 'https://example.com/iphone.jpg', '示例手机商品'),
('机械键盘', 2, 299.00, 200, 0, 1, 'https://example.com/keyboard.jpg', '示例数码配件'),
('运动耳机', 2, 199.00, 150, 0, 1, 'https://example.com/earphone.jpg', '示例耳机商品');

INSERT INTO t_seckill_product(product_id, seckill_price, total_stock, available_stock, start_time, end_time, version)
VALUES
(1, 6999.00, 10, 10, DATE_SUB(NOW(), INTERVAL 1 HOUR), DATE_ADD(NOW(), INTERVAL 1 DAY), 0);

INSERT INTO t_knowledge_doc(title, content, category, chunk_count, status)
VALUES
('退货政策', '商品签收后7天内，在不影响二次销售的情况下可以申请退货。', '售后', 1, 1),
('物流说明', '普通商品通常在48小时内发货，秒杀商品可能因订单量较大延迟发货。', '物流', 1, 1);

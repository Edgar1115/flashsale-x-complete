# FlashSale-X 完整后端项目代码

## 1. 项目功能

这是一个 Spring Boot + MyBatis-Plus + MySQL 的 FlashSale-X 后端项目骨架，包含：

- 通用返回结构：Result、ResultCode、PageResult
- 全局异常处理：BizException、GlobalExceptionHandler
- 商品模块：商品列表、商品详情、新增商品、修改商品、上架、下架
- 秒杀模块：新增秒杀商品、秒杀商品列表、秒杀下单、DB 乐观扣减库存
- 订单模块：查询订单、模拟支付、取消订单
- 智能客服 Agent：模拟 Tool Use，支持查询库存、查询订单、取消订单、查询物流
- 智能运维 Agent：模拟延迟、缓存等运维诊断
- 知识库模块：新增知识文档、关键词检索

说明：当前版本为了保证本地直接启动，不强制接入 Redis、RabbitMQ、Milvus。后续可以在此代码基础上继续升级为 Redis Lua 扣库存、RabbitMQ 异步下单、Milvus RAG 检索。

## 2. 启动步骤

### 2.1 创建数据库

在 MySQL 中执行：

```sql
source src/main/resources/db/schema.sql;
source src/main/resources/db/data.sql;
```

或在 DataGrip 中依次运行 `schema.sql` 和 `data.sql`。

### 2.2 修改数据库账号

修改：

```yaml
src/main/resources/application.yml
```

默认配置：

```yaml
username: root
password: root
```

改成你本地 MySQL 的账号密码。

### 2.3 启动项目

```bash
mvn spring-boot:run
```

启动成功后测试：

```bash
curl http://localhost:8080/api/health
```

## 3. 接口清单

### 健康检查

```http
GET /api/health
```

### 商品模块

```http
GET /api/products?page=1&size=10
GET /api/products/{id}
POST /api/admin/products
PUT /api/admin/products/{id}
PUT /api/admin/products/{id}/on-sale
PUT /api/admin/products/{id}/off-sale
```

### 秒杀模块

```http
POST /api/admin/seckill-products
GET /api/seckill-products?page=1&size=10
POST /api/seckill/order
```

### 订单模块

```http
GET /api/orders/{orderNo}
POST /api/orders/{orderNo}/pay
POST /api/orders/{orderNo}/cancel
```

### Agent 模块

```http
POST /api/agent/chat
POST /api/agent/ops
```

### 知识库模块

```http
POST /api/knowledge/docs
GET /api/knowledge/search?query=退货&topK=5
```

## 4. 典型测试请求

### 新增商品

```bash
curl -X POST http://localhost:8080/api/admin/products \
  -H "Content-Type: application/json" \
  -d '{
    "name":"测试商品",
    "categoryId":1,
    "price":99.90,
    "stock":100,
    "status":1,
    "coverUrl":"https://example.com/test.jpg",
    "description":"这是一个测试商品"
  }'
```

### 秒杀下单

```bash
curl -X POST http://localhost:8080/api/seckill/order \
  -H "Content-Type: application/json" \
  -d '{
    "seckillProductId":1,
    "userId":10001
  }'
```

### 智能客服查询库存

```bash
curl -X POST http://localhost:8080/api/agent/chat \
  -H "Content-Type: application/json" \
  -d '{
    "message":"查询商品1库存",
    "userId":10001,
    "sessionId":"s1"
  }'
```

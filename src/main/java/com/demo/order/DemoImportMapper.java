package com.demo.order;

import org.apache.ibatis.annotations.Mapper;

/** Synthetic, non-production import workloads for source-analysis presentation. */
@Mapper
public interface DemoImportMapper {
    record CustomerRow(long id, String nickname) {}
    record ProductRow(long id, String name, int stock, int price) {}
    record ItemRow(long orderId, long productId) {}
    record AuditRow(long id, long memberId, int amount) {}
    int insertCustomer(CustomerRow row);
    int insertProduct(ProductRow row);
    int insertOrderItem(ItemRow row);
    int insertAudit(AuditRow row);
}

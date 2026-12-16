package com.demo.order;

import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface OrderMapper {
    OrderResponse selectOrder(long id);
    List<OrderResponse> selectOrdersByMember(long memberId);
    int insertOrder(OrderRequest request);
    int insertOrderItems(OrderRequest request);
    int updateStatus(long id);
    List<OrderResponse> selectOrders(long memberId, String sort);
}
